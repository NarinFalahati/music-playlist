package main.java.com.ds.musicPlaylist;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class AudioPlayer {

    public static void main(String[] args) {
        List<String> audioPaths;

        try {
            audioPaths = parseArguments(args);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(1);
            return;
        }

        if (audioPaths.isEmpty()) {
            System.err.println("No audio tracks specified.");
            System.exit(1);
        }

        int exitCode = 0;

        for (String path : audioPaths) {
            File audioFile = new File(path);
            if (!audioFile.exists() || !audioFile.isFile()) {
                System.err.println("File not found: " + audioFile.getAbsolutePath());
                exitCode = exitCode == 0 ? 1 : exitCode;
                continue;
            }

            try {
                playAudioFile(audioFile);
            } catch (UnsupportedAudioFileException e) {
                System.err.println("Unsupported audio format (" + audioFile.getName() + "): " + e.getMessage());
                exitCode = exitCode == 0 ? 2 : exitCode;
            } catch (LineUnavailableException e) {
                System.err.println("Audio line unavailable (" + audioFile.getName() + "): " + e.getMessage());
                exitCode = exitCode == 0 ? 3 : exitCode;
            } catch (IOException e) {
                System.err.println("I/O error while playing " + audioFile.getName() + ": " + e.getMessage());
                exitCode = exitCode == 0 ? 4 : exitCode;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Playback was interrupted.");
                exitCode = 5;
                break;
            }
        }

        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }

    public static void playTrack(String path)
            throws UnsupportedAudioFileException, IOException, LineUnavailableException, InterruptedException {
        File audioFile = new File(path);
        if (!audioFile.exists() || !audioFile.isFile()) {
            throw new IllegalArgumentException("File not found: " + audioFile.getAbsolutePath());
        }
        playAudioFile(audioFile);
    }

    /**
     * Parses CLI arguments, supporting direct file paths or playlist files.
     */
    private static List<String> parseArguments(String[] args) {
        if (args.length == 0) {
            throw new IllegalArgumentException(
                    "Usage: java AudioPlayer <audio-file> [<audio-file>...] [-f <playlist.txt>] [--list <playlist.txt>]");
        }

        List<String> audioPaths = new ArrayList<>();

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            if ("-f".equals(arg) || "--file".equals(arg) || "--list".equals(arg)) {
                if (i + 1 >= args.length) {
                    throw new IllegalArgumentException("Missing playlist path after " + arg);
                }
                String playlist = args[++i];
                audioPaths.addAll(loadPlaylist(Paths.get(playlist)));
            } else if ("-h".equals(arg) || "--help".equals(arg)) {
                throw new IllegalArgumentException(
                        "Usage: java AudioPlayer <audio-file> [<audio-file>...] [-f <playlist.txt>] [--list <playlist.txt>]");
            } else {
                audioPaths.add(arg);
            }
        }

        return audioPaths;
    }

    /**
     * Loads audio paths from a playlist file, ignoring empty lines and comments.
     */
    private static List<String> loadPlaylist(Path playlistPath) {
        if (!Files.exists(playlistPath) || !Files.isRegularFile(playlistPath)) {
            throw new IllegalArgumentException("Playlist file not found: " + playlistPath.toAbsolutePath());
        }

        List<String> paths = new ArrayList<>();

        try {
            for (String line : Files.readAllLines(playlistPath, StandardCharsets.UTF_8)) {
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                paths.add(trimmed);
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Failed to read playlist file: " + e.getMessage());
        }

        return paths;
    }

    /**
     * Plays a single audio file and blocks until playback completes.
     */
    private static void playAudioFile(File audioFile)
            throws UnsupportedAudioFileException, IOException, LineUnavailableException, InterruptedException {

        try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile)) {
            Clip clip = AudioSystem.getClip();
            Object playbackMonitor = new Object();

            final boolean[] playbackCompleted = {false};

            LineListener listener = event -> {
                if (event.getType() == LineEvent.Type.STOP || event.getType() == LineEvent.Type.CLOSE) {
                    synchronized (playbackMonitor) {
                        playbackCompleted[0] = true;
                        playbackMonitor.notifyAll();
                    }
                }
            };

            try {
                clip.addLineListener(listener);
                clip.open(audioStream);
                clip.setFramePosition(0);

                System.out.println("Playing: " + audioFile.getName());
                clip.start();

                synchronized (playbackMonitor) {
                    while (!playbackCompleted[0]) {
                        playbackMonitor.wait();
                    }
                }

                System.out.println("Finished: " + audioFile.getName());
            } finally {
                clip.close();
            }
        }
    }
}

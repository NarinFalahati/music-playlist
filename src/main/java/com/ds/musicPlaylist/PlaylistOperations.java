package main.java.com.ds.musicPlaylist;
import javax.crypto.spec.PSource;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class PlaylistOperations {

    Scanner scanner = new Scanner(System.in);

    private static PlaylistOperations operations;

    private PlaylistOperations() {
    }

    public static PlaylistOperations getOperations() {
        if (operations == null) {
            operations = new PlaylistOperations();
        }
        return operations;
    }

    public void mergePlaylists(Logic logic) {

        Playlist playlist1 = null;
        Playlist playlist2 = null;

        System.out.println("enter the name of the first playlist :");
        String playlist1Name = scanner.nextLine().trim();

        for (Playlist p : logic.getPlaylists()) {
            if (p.getName().equalsIgnoreCase(playlist1Name)) {
                playlist1 = p;
                break;
            }
        }
        if (playlist1 == null) {
            System.out.println("COULD NOT FIND THE PLAYLIST: " + playlist1);
            return;
        }

        System.out.println("enter the name of the second playlist :");
        String playlist2Name = scanner.nextLine().trim();

        for (Playlist p : logic.getPlaylists()) {
            if (p.getName().equalsIgnoreCase(playlist2Name)) {
                playlist2 = p;
                break;
            }
        }
        if (playlist2 == null) {
            System.out.println("COULD NOT FIND THE PLAYLIST: " + playlist2);
            return;
        }

        String newName = playlist1Name + playlist2Name;
        Playlist mergedPlaylist = new Playlist(newName);

        MusicNode current = playlist1.getHead();
        while (current != null) {
            MusicNode copied = new MusicNode(current.getArtistName(), current.getTrackName(), current.getReleaseDate(), current.getGenre(), current.getLen(), current.getTopic());
            mergedPlaylist.addMusic(copied);
            current = current.getNext();
        }

        current = playlist2.getHead();
        while (current != null) {
            MusicNode copied = new MusicNode(current.getArtistName(), current.getTrackName(), current.getReleaseDate(), current.getGenre(), current.getLen(), current.getTopic());
            mergedPlaylist.addMusic(copied);
            current = current.getNext();
        }
    }

    public void shuffleMerge(Logic logic) {

        System.out.println("Enter the names of the playlists to merge (separated by commas):");
        String inputNames = scanner.nextLine().trim();
        String[] playlistNames = inputNames.split(",");

        List<MusicNode> allCopiedNodes = new ArrayList<>();

        StringBuilder newNameBuilder = new StringBuilder();
        int foundCount = 0;

        for (String name : playlistNames) {
            String trimmedName = name.trim();
            Playlist targetPlaylist = null;

            for (Playlist p : logic.getPlaylists()) {
                if (p.getName().equalsIgnoreCase(trimmedName)) {
                    targetPlaylist = p;
                    break;
                }
            }

            if (targetPlaylist != null) {
                foundCount++;
                if (newNameBuilder.length() > 0) {
                    newNameBuilder.append(" & ");
                }
                newNameBuilder.append(trimmedName);

                MusicNode current = targetPlaylist.getHead();
                while (current != null) {
                    MusicNode copied = new MusicNode(
                            current.getArtistName(),
                            current.getTrackName(),
                            current.getReleaseDate(),
                            current.getGenre(),
                            current.getLen(),
                            current.getTopic()
                    );
                    allCopiedNodes.add(copied);
                    current = current.getNext();
                }
            }
        }

        if (foundCount < 2) {
            System.out.println("Error: At least two playlists must be found to perform a shuffle merge.");
            return;
        }
        if (allCopiedNodes.isEmpty()) {
            System.out.println("Error: All selected playlists are empty.");
            return;
        }

        Collections.shuffle(allCopiedNodes);

        String mergedName = "Shuffled: " + newNameBuilder;
        Playlist mergedPlaylist = new Playlist(mergedName);

        for (MusicNode node : allCopiedNodes) {
            mergedPlaylist.addMusic(node);
        }

        logic.getPlaylists().add(mergedPlaylist);
        System.out.println("Successfully created shuffled playlist: " + mergedName + " with " + allCopiedNodes.size() + " tracks.");
    }

    public void sortNamePlaylist(Logic logic) {
        System.out.println("enter the name of the playlist :");
        String playlistName = scanner.nextLine().trim();

        Playlist targetPlaylist = null;

        for (Playlist p : logic.getPlaylists()) {
            if (p.getName().equalsIgnoreCase(playlistName)) {
                targetPlaylist = p;
                break;
            }
        }

        if (targetPlaylist == null) {
            System.out.println("COULD NOT FIND THE PLAYLIST: " + playlistName);
            return;
        }

        targetPlaylist.sortByNameBubble();
        System.out.println("Playlist '" + playlistName + "' sorted successfully by track name.");
    }

    public void sortArtistPlaylist(Logic logic) {
        System.out.println("enter the name of the playlist :");
        String playlistName = scanner.nextLine().trim();

        Playlist targetPlaylist = null;

        for (Playlist p : logic.getPlaylists()) {
            if (p.getName().equalsIgnoreCase(playlistName)) {
                targetPlaylist = p;
                break;
            }
        }

        if (targetPlaylist == null) {
            System.out.println("COULD NOT FIND THE PLAYLIST: " + playlistName);
            return;
        }

        targetPlaylist.sortByArtistBubble();
        System.out.println("Playlist '" + playlistName + "' sorted successfully by artist name.");
    }

    public void sortReleasePlaylist(Logic logic) {
        System.out.println("enter the name of the playlist :");
        String playlistName = scanner.nextLine().trim();

        Playlist targetPlaylist = null;

        for (Playlist p : logic.getPlaylists()) {
            if (p.getName().equalsIgnoreCase(playlistName)) {
                targetPlaylist = p;
                break;
            }
        }

        if (targetPlaylist == null) {
            System.out.println("COULD NOT FIND THE PLAYLIST: " + playlistName);
            return;
        }

        targetPlaylist.sortByReleaseBubble();
        System.out.println("Playlist '" + playlistName + "' sorted successfully by release date.");
    }

    public void filterByRelease(Logic logic) {
        System.out.println("enter the name of the playlist you want to filter by release date:");
        String playlistName = scanner.nextLine().trim();
        System.out.println("enter the release year of the musics you want to have :");
        String year = scanner.nextLine().trim();

        Playlist targetPlaylist = null;

        for (Playlist p : logic.getPlaylists()) {
            if (p.getName().equalsIgnoreCase(playlistName)) {
                targetPlaylist = p;
                break;
            }
        }

        if (targetPlaylist == null) {
            System.out.println("COULD NOT FIND THE PLAYLIST: " + playlistName);
            return;
        }

        String fPlaylistName = "f" + targetPlaylist.getName() + "ByRelease" + year;
        Playlist newPlaylist = new Playlist(fPlaylistName);

        MusicNode current = targetPlaylist.getHead();
        while (current != null) {

            if (current.getReleaseDate().equals(year)) {


                MusicNode copied = new MusicNode(
                        current.getArtistName(),
                        current.getTrackName(),
                        current.getReleaseDate(),
                        current.getGenre(),
                        current.getLen(),
                        current.getTopic()
                );

                newPlaylist.addMusic(copied);
            }
            current = current.getNext();
        }

        if (newPlaylist.getHead() != null) {
            logic.getPlaylists().add(newPlaylist);
            System.out.println("New playlist '" + fPlaylistName + "' created successfully.");
        } else {
            System.out.println("No music found in " + playlistName + " released in " + year);
        }
    }

    public void filterByArtist(Logic logic) {
        System.out.println("enter the name of the playlist you want to filter by artist:");
        String playlistName = scanner.nextLine().trim();
        System.out.println("enter the artist of the musics you want to have :");
        String artist = scanner.nextLine().trim();

        Playlist targetPlaylist = null;

        for (Playlist p : logic.getPlaylists()) {
            if (p.getName().equalsIgnoreCase(playlistName)) {
                targetPlaylist = p;
                break;
            }
        }

        if (targetPlaylist == null) {
            System.out.println("COULD NOT FIND THE PLAYLIST: " + playlistName);
            return;
        }

        String fPlaylistName = "f" + targetPlaylist.getName() + "ByRelease" + artist;
        Playlist newPlaylist = new Playlist(fPlaylistName);

        MusicNode current = targetPlaylist.getHead();
        while (current != null) {

            if (current.getArtistName().equals(artist)) {


                MusicNode copied = new MusicNode(
                        current.getArtistName(),
                        current.getTrackName(),
                        current.getReleaseDate(),
                        current.getGenre(),
                        current.getLen(),
                        current.getTopic()
                );

                newPlaylist.addMusic(copied);
            }
            current = current.getNext();
        }

        if (newPlaylist.getHead() != null) {
            logic.getPlaylists().add(newPlaylist);
            System.out.println("New playlist '" + fPlaylistName + "' created successfully.");
        } else {
            System.out.println("No music found in " + playlistName + " by " + artist);
        }
    }

    public void filterByGenre(Logic logic) {
        System.out.println("enter the name of the playlist you want to filter by genre:");
        String playlistName = scanner.nextLine().trim();
        System.out.println("enter the genre of the musics you want to have :");
        String genre = scanner.nextLine().trim();

        Playlist targetPlaylist = null;

        for (Playlist p : logic.getPlaylists()) {
            if (p.getName().equalsIgnoreCase(playlistName)) {
                targetPlaylist = p;
                break;
            }
        }

        if (targetPlaylist == null) {
            System.out.println("COULD NOT FIND THE PLAYLIST: " + playlistName);
            return;
        }

        String fPlaylistName = "f" + targetPlaylist.getName() + "In" + genre;
        Playlist newPlaylist = new Playlist(fPlaylistName);

        MusicNode current = targetPlaylist.getHead();
        while (current != null) {

            if (current.getGenre().equals(genre)) {


                MusicNode copied = new MusicNode(
                        current.getArtistName(),
                        current.getTrackName(),
                        current.getReleaseDate(),
                        current.getGenre(),
                        current.getLen(),
                        current.getTopic()
                );

                newPlaylist.addMusic(copied);
            }
            current = current.getNext();
        }

        if (newPlaylist.getHead() != null) {
            logic.getPlaylists().add(newPlaylist);
            System.out.println("New playlist '" + fPlaylistName + "' created successfully.");
        } else {
            System.out.println("No music found in " + playlistName + " in " + genre);
        }
    }

    public void shufflePlay(Logic logic) {
        System.out.println("Enter the name of the playlist you want to shuffle and play:");
        String playlistName = scanner.nextLine().trim();

        Playlist targetPlaylist = null;

        for (Playlist p : logic.getPlaylists()) {
            if (p.getName().equalsIgnoreCase(playlistName)) {
                targetPlaylist = p;
                break;
            }
        }

        if (targetPlaylist == null) {
            System.out.println("COULD NOT FIND THE PLAYLIST: " + playlistName);
            return;
        }

        if (targetPlaylist.getHead() == null) {
            System.out.println("Playlist " + playlistName + " is empty.");
            return;
        }

        List<MusicNode> playableTracks = new ArrayList<>();
        MusicNode current = targetPlaylist.getHead();
        while (current != null) {
            playableTracks.add(current);
            current = current.getNext();
        }

        Collections.shuffle(playableTracks);

        System.out.println(" Starting SHUFFLE Playback for: " + targetPlaylist.getName());

        for (MusicNode track : playableTracks) {
            String path = track.getPath();
            System.out.println("Now playing (Shuffle): " + track.getTrackName() + " by " + track.getArtistName());

            try {
                AudioPlayer.playTrack(path);
            } catch (IllegalArgumentException e) {
                System.err.println("Skipping missing track: " + track.getTrackName() + " (" + e.getMessage() + ")");
            } catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
                System.err.println("Error playing " + track.getTrackName() + ": " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Playback interrupted. Stopping shuffle play.");
                break;
            }
        }

        System.out.println("--- Finished SHUFFLE playing " + targetPlaylist.getName() + " ---");
    }

    public void normalPlay(Logic logic) {
        System.out.println("Enter the name of the playlist you want to play:");
        String playlistName = scanner.nextLine().trim();

        Playlist targetPlaylist = null;
        for (Playlist p : logic.getPlaylists()) {
            if (p.getName().equalsIgnoreCase(playlistName)) {
                targetPlaylist = p;
                break;
            }
        }

        if (targetPlaylist == null) {
            System.out.println("COULD NOT FIND THE PLAYLIST: " + playlistName);
            return;
        }

        if (targetPlaylist.getHead() == null) {
            System.out.println("Playlist " + playlistName + " is empty.");
            return;
        }

        System.out.println("Playing playlist " + targetPlaylist.getName());

        MusicNode current = targetPlaylist.getHead();
        while (current != null) {
            String path = current.getPath();
            System.out.println("Now playing: " + current.getTrackName());

            try {
                AudioPlayer.playTrack(path);
                System.out.println(current.getTrackName() + current.getArtistName());
            } catch (IllegalArgumentException e) {
                System.err.println("Skipping missing track: " + e.getMessage());
            } catch (UnsupportedAudioFileException | LineUnavailableException | IOException e) {
                System.err.println("Error playing " + current.getTrackName() + ": " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Playback interrupted. Stopping playlist.");
                break;
            }

            current = current.getNext();
        }

        System.out.println("Finished playing " + targetPlaylist.getName());
    }
}



package main.java.com.ds.musicPlaylist;
import java.util.Scanner;

public class PlaylistManager {


    Scanner scanner = new Scanner(System.in);
    private static PlaylistManager manager;

    private PlaylistManager() {
    }

    public static PlaylistManager getManager() {
        if (manager == null) {
            manager = new PlaylistManager();
        }
        return manager;
    }

    public void createPlaylist(Logic logic){
        System.out.println("enter the name of the playlist :");
        String name = scanner.nextLine();
        Playlist playlist = new Playlist(name);
        logic.getPlaylists().add(playlist);
    }

    public void likeSong(Logic logic){
        System.out.println("enter the name of the song :");
        String name = scanner.nextLine();
        for (MusicNode music : logic.getMusics()){
            if (music.getTrackName().equalsIgnoreCase(name)){
                music.setLikes(music.getLikes()+1);
                logic.getLikedSongs().add(music);
            }
            else System.out.println("COULD NOT FIND THE SONG!");
        }
    }

    public void disLikeSong(Logic logic){
        System.out.println("enter the name of the song :");
        String name = scanner.nextLine();
        for (MusicNode music : logic.getMusics()){
            if (music.getTrackName().equalsIgnoreCase(name)){
                music.setLikes(music.getLikes()-1);
                logic.getLikedSongs().remove(music);
            }
            else System.out.println("COULD NOT FIND THE SONG!");
        }
    }

    public void addToPlaylist(Logic logic){
        System.out.println("enter the name of the song to add :");
        String trackName = scanner.nextLine().trim();

        System.out.println("enter the name of the playlist to add to :");
        String playlistName = scanner.nextLine().trim();

        if (trackName.isEmpty() || playlistName.isEmpty()){
            System.out.println("ERROR: Song name and playlist name cannot be empty.");
            return;
        }

        Playlist targetPlaylist = null;
        MusicNode targetMusic = null;
        for (Playlist p : logic.getPlaylists()){
            if (p.getName().equalsIgnoreCase(playlistName)){
                targetPlaylist = p;
                break;
            }
        }

        for (MusicNode m : logic.getMusics()){
            if (m.getTrackName().equalsIgnoreCase(trackName)){
                targetMusic = m;
                break;
            }
        }
        if (targetPlaylist == null){
            System.out.println("ERROR: Playlist " + playlistName + " not found.");
            return;
        }
        boolean success = targetPlaylist.addMusic(targetMusic);

        if (success) {
            System.out.println("SUCCESS: Song " + trackName + " added to playlist " + playlistName);
        } else {
            System.err.println("ERROR: Song " + trackName + " was not found in playlist " + playlistName );
        }
    }

    public void removeFromPlaylist(Logic logic) {
        System.out.println("Enter the name of the song to remove:");
        String trackName = scanner.nextLine().trim();

        System.out.println("Enter the name of the playlist to remove from:");
        String playlistName = scanner.nextLine().trim();

        if (trackName.isEmpty() || playlistName.isEmpty()) {
            System.err.println("ERROR: Song name and playlist name cannot be empty.");
            return;
        }

        Playlist targetPlaylist = null;
        for (Playlist playlist : logic.getPlaylists()) {
            if (playlist.getName().equalsIgnoreCase(playlistName)) {
                targetPlaylist = playlist;
                break;
            }
        }

        if (targetPlaylist == null) {
            System.err.println("ERROR: Playlist " + playlistName + " not found.");
            return;
        }
        boolean success = targetPlaylist.deleteMusic(trackName);

        if (success) {
            System.out.println("SUCCESS: Song " + trackName + " removed from playlist " + playlistName );
        } else {
            System.err.println("ERROR: Song " + trackName + " was not found in playlist " + playlistName );
        }
    }

}

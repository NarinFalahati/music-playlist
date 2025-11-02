package main.java.com.ds.musicPlaylist;

import java.util.ArrayList;
import java.util.List;

public class Logic {
    private List<Playlist> playlists;
    private List<MusicNode> musics;
    private List<MusicNode> likedSongs;

    public List<MusicNode> getLikedSongs() {
        return likedSongs;
    }

    public void setLikedSongs(List<MusicNode> likedSongs) {
        this.likedSongs = likedSongs;
    }

    public List<Playlist> getPlaylists() {
        return playlists;
    }

    public void setPlaylists(List<Playlist> playlists) {
        this.playlists = playlists;
    }

    public List<MusicNode> getMusics() {
        return musics;
    }

    public void setMusics(List<MusicNode> musics) {
        this.musics = musics;
    }

    public Logic() {
        playlists = new ArrayList<>();
        musics = new ArrayList<>();
        likedSongs = new ArrayList<>();
    }
}

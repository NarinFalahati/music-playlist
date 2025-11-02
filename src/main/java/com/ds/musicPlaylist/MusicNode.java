package main.java.com.ds.musicPlaylist;

public class MusicNode {
    private String artistName;
    private String trackName;
    private String releaseDate;
    private String genre;
    private String len;
    private String topic;
    private int likes;
    private String path;

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    private MusicNode next;
    private MusicNode prev;

    public MusicNode getPrev() {
        return prev;
    }

    public void setPrev(MusicNode prev) {
        this.prev = prev;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public String getTrackName() {
        return trackName;
    }

    public void setTrackName(String trackName) {
        this.trackName = trackName;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getLen() {
        return len;
    }

    public void setLen(String len) {
        this.len = len;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public MusicNode getNext() {
        return next;
    }

    public void setNext(MusicNode next) {
        this.next = next;
    }

    public MusicNode(String artist_name, String track_name, String release_date, String genre, String len, String topic) {
        this.artistName = artist_name;
        this.trackName = track_name;
        this.releaseDate = release_date;
        this.genre = genre;
        this.len = len;
        this.topic = topic;
        this.likes = 0;
        this.next = null;
        this.prev = null;
        this.path = "src/main/resources/" + track_name + ".wav";
    }
}

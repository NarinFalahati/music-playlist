package main.java.com.ds.musicPlaylist;

public class Playlist {
    private MusicNode head;
    private MusicNode tail;
    private MusicNode prev;
    private String name;

    public MusicNode getPrev() {
        return prev;
    }

    public void setPrev(MusicNode prev) {
        this.prev = prev;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MusicNode getHead() {
        return head;
    }

    public void setHead(MusicNode head) {
        this.head = head;
    }

    public MusicNode getTail() {
        return tail;
    }

    public void setTail(MusicNode tail) {
        this.tail = tail;
    }

    public Playlist(String name) {
        this.head = null;
        this.tail = null;
        this.prev = null;
        this.name = name;
    }

    public boolean deleteMusic(String trackName) {

        MusicNode current = this.head;
        MusicNode previous = null;

        if (this.head == null) {
            return false;
        }

        //remove from first
        if (current.getTrackName().equalsIgnoreCase(trackName)) {
            this.head = current.getNext();
            if (this.head == null) { this.tail = null; }

            return true;
        }

        //remove from mid
        while (current != null && !current.getTrackName().equalsIgnoreCase(trackName)) {
            previous = current;
            current = current.getNext();
        }

        if (current != null && current.getTrackName().equalsIgnoreCase(trackName)) {
            previous.setNext(current.getNext());

            if (current.getNext() == null) {
                 this.tail = previous;
             }

            return true;
        }
        else return false;
    }

    public boolean addMusic(MusicNode musicNode){
        if (musicNode == null) {
            return false;
        }

        if (this.head == null) {
            this.head = musicNode;
            this.tail = musicNode;
            musicNode.setNext(null);
            return true;
        }

        else {
            this.tail.setNext(musicNode);
            this.tail = musicNode;
            musicNode.setNext(null);
            return true;
        }
    }

    public void sortByNameBubble() {
        if (this.head == null || this.head == this.tail) {
            return;
        }

        boolean swapped;

        do {
            swapped = false;
            MusicNode current = this.head;

            while (current != null && current.getNext() != null) {
                MusicNode nextNode = current.getNext();

                if (current.getTrackName().compareToIgnoreCase(nextNode.getTrackName()) > 0) {

                    MusicNode prevNode = current.getPrev();
                    MusicNode nextNextNode = nextNode.getNext();

                    current.setNext(nextNode.getNext());
                    current.setPrev(nextNode);

                    nextNode.setNext(current);
                    nextNode.setPrev(current.getPrev());

                    if (nextNextNode != null) {
                        nextNextNode.setPrev(current);
                    } else {
                        this.tail = current;
                    }

                    if (prevNode != null) {
                        prevNode.setNext(nextNode);
                    } else {
                        this.head = nextNode;
                    }

                    swapped = true;
                    current = nextNode;
                }

                current = current.getNext();
            }

        }
        while (swapped);
    }

    public void sortByArtistBubble() {
        if (this.head == null || this.head == this.tail) {
            return;
        }

        boolean swapped;

        do {
            swapped = false;
            MusicNode current = this.head;

            while (current != null && current.getNext() != null) {
                MusicNode nextNode = current.getNext();

                if (current.getArtistName().compareToIgnoreCase(nextNode.getArtistName()) > 0) {

                    MusicNode prevNode = current.getPrev();
                    MusicNode nextNextNode = nextNode.getNext();

                    current.setNext(nextNode.getNext());
                    current.setPrev(nextNode);

                    nextNode.setNext(current);
                    nextNode.setPrev(current.getPrev());

                    if (nextNextNode != null) {
                        nextNextNode.setPrev(current);
                    } else {
                        this.tail = current;
                    }

                    if (prevNode != null) {
                        prevNode.setNext(nextNode);
                    } else {
                        this.head = nextNode;
                    }

                    swapped = true;
                    current = nextNode;
                }

                current = current.getNext();
            }

        }
        while (swapped);
    }

    public void sortByReleaseBubble() {
        if (this.head == null || this.head == this.tail) {
            return;
        }

        boolean swapped;

        do {
            swapped = false;
            MusicNode current = this.head;

            while (current != null && current.getNext() != null) {
                MusicNode nextNode = current.getNext();

                if (current.getReleaseDate().compareToIgnoreCase(nextNode.getReleaseDate()) > 0) {

                    MusicNode prevNode = current.getPrev();
                    MusicNode nextNextNode = nextNode.getNext();

                    current.setNext(nextNode.getNext());
                    current.setPrev(nextNode);

                    nextNode.setNext(current);
                    nextNode.setPrev(current.getPrev());

                    if (nextNextNode != null) {
                        nextNextNode.setPrev(current);
                    } else {
                        this.tail = current;
                    }

                    if (prevNode != null) {
                        prevNode.setNext(nextNode);
                    } else {
                        this.head = nextNode;
                    }

                    swapped = true;
                    current = nextNode;
                }

                current = current.getNext();
            }

        }
        while (swapped);
    }
}

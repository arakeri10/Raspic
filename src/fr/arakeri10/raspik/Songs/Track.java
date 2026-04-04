package fr.arakeri10.raspik.Songs;

public class Track {

    private static int trackID = 0;

    private String name;
    private String artist;
    private String album;

    public Track(String name, String artist, String album) {
        this.name = name;
        this.artist = artist;
        this.album = album;
        trackID++;
    }

}

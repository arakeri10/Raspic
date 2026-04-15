package fr.arakeri10.raspik.songs;

public class Track {

    private static int trackID = 0;
    private final int tid;

    private final String name;
    private final int duration; // in seconds
    private final String artist;


    public Track(String name, int duration, String artist) {
        this.name = name;
        this.duration = duration;
        this.artist = artist;
        this.tid = trackID;
        trackID++;
    }

    public Track(String name, int duration){
        this.name = name;
        this.duration = duration;
        this.artist = null;
        this.tid = trackID;
        trackID++;
    }

    public void play() {
        System.out.println("Track " + this.name + "(ID: " + trackID + ") is playing.");
        try {
            Thread.sleep(duration * 1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public String getName() {
        return name;
    }

    public int getDuration() {
        return duration;
    }

    public String getArtist() {
        if (artist == null) {
            return "";
        }
        return artist;
    }

    public int getTrackID() {
        return tid;
    }

    @Override
    public String toString() {
        return "Track{" +
                "name='" + name + '\'' +
                ", duration=" + duration +
                ", artist='" + artist + '\'' +
                ", trackID=" + tid +
                '}';
    }

}

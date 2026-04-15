package fr.arakeri10.raspik.songs;

import fr.arakeri10.raspik.artist.Group;
import fr.arakeri10.raspik.artist.Solo;

import java.util.ArrayList;

public class Albums {

    private static int albumID = 0;
    private final int id;

    private String name;
    private String description;

    private Solo artist;
    private Group group;

    private ArrayList<String> tracks;

    public Albums() {
        this.name = "None";
        this.artist = null;
        this.group = null;
        this.tracks = new ArrayList<>();
        this.id = albumID;
        albumID++;
    }

    public Albums(String name, String description, Solo artist) {
        this.name = name;
        this.description = description;
        this.artist = artist;
        this.tracks = new ArrayList<>();
        this.id = albumID;
        albumID++;
    }

    public Albums(String name, String description, Group group) {
        this.name = name;
        this.description = description;
        this.group = group;
        this.tracks = new ArrayList<>();
        this.id = albumID;
        albumID++;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Solo getArtist() {
        return artist;
    }

    public Group getGroup() {
        return group;
    }

    public ArrayList<String> getTracks() {
        return tracks;
    }

    public void addTrack(String track) {
        if (!this.tracks.contains(track)) this.tracks.add(track);
    }

    public void removeTrack(String track) {
        this.tracks.remove(track);
    }

    @Override
    public String toString() {
        return "Album: " + this.name + " | Artist: " + (artist != null ? artist.getName() : group != null ? group.getName() : "?") + " | Description: " + this.description;
    }

    public int getAlbumID() {
        return id;
    }

    public static void syncCounter(ArrayList<Albums> loaded) {
        int max = -1;
        for (Albums a : loaded) {
            if (a.id > max) max = a.id;
        }
        albumID = max + 1;
    }
}

package fr.arakeri10.raspik.artist;

import fr.arakeri10.raspik.songs.Albums;
import fr.arakeri10.raspik.songs.Track;

import java.util.ArrayList;

public class Solo {

    private static int soloID = 0;

    private String name;
    private String description;

    private ArrayList<Albums> albums;
    private ArrayList<Track> tracks;

    public Solo(String name, String description) {
        this.name = name;
        this.description = description;
        this.albums = new ArrayList<>();
        this.tracks = new ArrayList<>();
        soloID++;
    }

    public Solo(String name){
        this.name = name;
        this.description = "None";

        this.albums = new ArrayList<>();
        this.tracks = new ArrayList<>();

        soloID++;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public ArrayList<Albums> getAlbums() {
        return albums;
    }

    public ArrayList<Track> getTracks() {
        return tracks;
    }

    @Override
    public String toString() {
        return "Solo{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", albums=" + albums +
                ", tracks=" + tracks +
                '}';
    }

    public static int getSoloID() {
        return soloID;
    }
}

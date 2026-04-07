package fr.arakeri10.raspik.songs;

import fr.arakeri10.raspik.users.Subscribed;

import java.sql.Struct;
import java.util.ArrayList;
import java.util.SimpleTimeZone;

public class Playlist {

    private static int playlistID = 0;

    private String name;
    private String description;
    private ArrayList<String> author;

    private ArrayList<String> tracks;

     public Playlist(String name, String description, String author) {
        this.name = name;
        this.description = description;
        this.author = new ArrayList<>();
        this.author.add(author);
        this.tracks = new ArrayList<>();
        playlistID++;
    }

     public void addTrack(String track, String author) {
         if (!this.author.contains(author)) return;
         if (!this.tracks.contains(track))  this.tracks.add(track);
    }

     public void removeTrack(String track, String author) {
            if (!this.author.contains(author)) return;
            if (this.tracks.contains(track)) this.tracks.remove(track);
    }

     public String getName() {
        return name;
    }

     public String getDescription() {
        return description;
    }

     public ArrayList<String> getAuthor() {
        return author;
    }

     public ArrayList<String> getTracks() {
        return tracks;
    }

    public void addAuthor(String author) {
        if (!this.author.contains(author)) this.author.add(author);
    }

     public void removeAuthor(String author) {
        this.author.remove(author);
    }

}

package fr.arakeri10.raspik.Songs;

import fr.arakeri10.raspik.Songs.Track;
import fr.arakeri10.raspik.Users.Subscribed;

import java.util.ArrayList;

public class Playlist {

    private static int playlistID = 0;

    private String name;
    private String description;
    private ArrayList<Subscribed> author;

    private ArrayList<Track> tracks;

     public Playlist(String name, String description, Subscribed author) {
        this.name = name;
        this.description = description;
        this.author = new ArrayList<>();
        this.author.add(author);
        this.tracks = new ArrayList<>();
        playlistID++;
    }

     public void addTrack(Track track, Subscribed author) {
         if (!this.author.contains(author)) return;
         if (!this.tracks.contains(track))  this.tracks.add(track);
    }

     public void removeTrack(Track track, Subscribed author) {
            if (!this.author.contains(author)) return;
            if (this.tracks.contains(track)) this.tracks.remove(track);
    }

     public String getName() {
        return name;
    }

     public String getDescription() {
        return description;
    }

     public ArrayList<Subscribed> getAuthor() {
        return author;
    }

     public ArrayList<Track> getTracks() {
        return tracks;
    }

    public void addAuthor(Subscribed author) {
        if (!this.author.contains(author)) this.author.add(author);
    }

     public void removeAuthor(Subscribed author) {
        if (this.author.contains(author)) this.author.remove(author);
    }

}

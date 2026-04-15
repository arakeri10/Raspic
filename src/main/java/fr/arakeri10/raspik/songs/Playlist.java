package fr.arakeri10.raspik.songs;

import java.util.ArrayList;

public class Playlist {

    private static int playlistID = 0;

    private final int id;
    private String name;
    private String description;
    private ArrayList<Integer> author;
    private boolean collaborative;

    private ArrayList<String> tracks;

    public Playlist(String name, String description, int author) {
        this.name = name;
        this.description = description;
        this.author = new ArrayList<>();
        this.author.add(author);
        this.tracks = new ArrayList<>();
        this.collaborative = false;
        this.id = playlistID;
        playlistID++;
    }

    public Playlist(String name, String description, int author, boolean collaborative) {
        this.name = name;
        this.description = description;
        this.author = new ArrayList<>();
        this.author.add(author);
        this.tracks = new ArrayList<>();
        this.collaborative = collaborative;
        this.id = playlistID;
        playlistID++;
    }

    public void addTrack(String track, int authorID) {
        if (!this.collaborative && !this.author.contains(authorID)) return;
        if (this.collaborative && !this.author.contains(authorID)) return;
        if (!this.tracks.contains(track)) this.tracks.add(track);
    }

    // Ancienne méthode conservée pour compatibilité
    public void addTrack(String track, String author) {
        if (!this.tracks.contains(track)) this.tracks.add(track);
    }

    public void removeTrack(String track, int authorID) {
        if (!this.collaborative && !this.author.contains(authorID)) return;
        if (this.collaborative && !this.author.contains(authorID)) return;
        this.tracks.remove(track);
    }

    public void removeTrack(String track, String author) {
        if (this.tracks.contains(track)) this.tracks.remove(track);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ArrayList<Integer> getAuthor() {
        return author;
    }

    public ArrayList<String> getTracks() {
        return tracks;
    }

    public boolean isCollaborative() {
        return collaborative;
    }

    public void setCollaborative(boolean collaborative) {
        this.collaborative = collaborative;
    }

    public void addAuthor(int authorID) {
        if (!this.author.contains(authorID)) this.author.add(authorID);
    }

    public void removeAuthor(int authorID) {
        // On ne peut pas retirer le créateur original (premier de la liste)
        if (this.author.indexOf(authorID) > 0) {
            this.author.remove(Integer.valueOf(authorID));
        }
    }

    // Ancienne méthode conservée pour compatibilité
    public void removeAuthor(String author) {
        this.author.remove(author);
    }

    public int getId() {
        return id;
    }

    public boolean isAuthor(int userID) {
        return this.author.contains(userID);
    }

    @Override
    public String toString() {
        return "Playlist{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", collaborative=" + collaborative +
                ", tracks=" + tracks.size() +
                ", contributors=" + author.size() +
                '}';
    }
}

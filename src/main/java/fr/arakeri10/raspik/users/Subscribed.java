package fr.arakeri10.raspik.users;

import fr.arakeri10.raspik.songs.Playlist;
import fr.arakeri10.raspik.songs.Track;

import java.util.ArrayList;

public class Subscribed extends User {

    private final ArrayList<Playlist> playlists;
    private final ArrayList<Track> history;

    public Subscribed(){
        super("User", "User", "", "User", "User");
        playlists = new ArrayList<>();
        history = new ArrayList<>();
    }

    public Subscribed(String email, String password){
        super("User", "User", email, "User", password);
        playlists = new ArrayList<>();
        history = new ArrayList<>();
    }

    public Subscribed(String firstName, String lastName, String email, String pseudo, String password) {
        super(firstName, lastName, email, pseudo, password);
        history = new ArrayList<>();
        playlists = new ArrayList<>();
    }

    public static Subscribed login(ArrayList<User> users, String email, String password) {
        for (User user : users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(String.valueOf(password.hashCode()))) {
                if (user instanceof Subscribed) {
                    System.out.println("Subscribed found");
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    return (Subscribed) user;
                }
            }
        }
        System.out.println("Subscribed user not found");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public ArrayList<Track> getHistory() {
        return history;
    }

    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }

    public void addPlaylist(Playlist playlist) {
        playlists.add(playlist);
    }
}

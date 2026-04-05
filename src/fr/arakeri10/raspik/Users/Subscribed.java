package fr.arakeri10.raspik.Users;

import fr.arakeri10.raspik.Songs.Playlist;

import java.util.ArrayList;

public class Subscribed extends User {

    private ArrayList<Playlist> playlists;

    public Subscribed(){
        super("User", "User", "", "User", "User");
        playlists = new ArrayList<>();
    }

    public Subscribed(String firstName, String lastName, String email, String pseudo, String password) {
        super(firstName, lastName, email, pseudo, password);
    }

    public static Subscribed login(ArrayList<User> users, String email, String password) {
        for (User user : users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(String.valueOf(password.hashCode()))) {
                if (user instanceof Subscribed) {
                    return (Subscribed) user;
                }
            }
        }
        return null;
    }
}

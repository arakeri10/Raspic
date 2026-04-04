package fr.arakeri10.raspik.software;

import fr.arakeri10.raspik.Artist.Group;
import fr.arakeri10.raspik.Artist.Solo;
import fr.arakeri10.raspik.Songs.Albums;
import fr.arakeri10.raspik.Songs.Playlist;
import fr.arakeri10.raspik.Users.User;
import fr.arakeri10.raspik.Users.Visitor;

import java.util.ArrayList;

public class Software {

    private ArrayList<User> users;
    private ArrayList<Albums> albums;
    private ArrayList<Playlist> playlists;
    private ArrayList<Group> groups;
    private ArrayList<Solo> solos;
    private ArrayList<Visitor> visitors;

    public  Software() {
        this.users = new ArrayList<>();
        this.albums = new ArrayList<>();
        this.playlists = new ArrayList<>();
        this.groups = new ArrayList<>();
        this.solos = new ArrayList<>();
        this.visitors = new ArrayList<>();

    }

    public void run(){

        while (true) {

        }
    }


}

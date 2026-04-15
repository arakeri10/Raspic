package fr.arakeri10.raspik.software;

import fr.arakeri10.raspik.artist.Group;
import fr.arakeri10.raspik.artist.Solo;
import fr.arakeri10.raspik.data.fileManager.FileManager;
import fr.arakeri10.raspik.data.serializer.Serializer;
import fr.arakeri10.raspik.hmi.Menu;
import fr.arakeri10.raspik.ressouces.Choice;
import fr.arakeri10.raspik.songs.Albums;
import fr.arakeri10.raspik.songs.Playlist;
import fr.arakeri10.raspik.songs.Track;
import fr.arakeri10.raspik.users.Administrator;
import fr.arakeri10.raspik.users.Subscribed;
import fr.arakeri10.raspik.users.User;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

public class Software {

    private ArrayList<User> users;
    private ArrayList<Albums> albums;
    private ArrayList<Track> tracks;
    private ArrayList<Playlist> playlists;
    private ArrayList<Group> groups;
    private ArrayList<Solo> solos;

    private MenuManager menuManager = new MenuManager();

    private FileManager fileManager = new FileManager();

    private Serializer serializer = new Serializer();

    private File directory = new File("Data");
    private HashMap<String, String> files = new HashMap<>();


    public Software() {
        this.users = new ArrayList<>();
        this.albums = new ArrayList<>();
        this.playlists = new ArrayList<>();
        this.groups = new ArrayList<>();
        this.solos = new ArrayList<>();

        this.users.add(new Administrator("toto@tata.com", "toto"));

        initFile();

    }

    public void run() {
        Menu.clearScreen();
        while (menuManager.getChoice() != Choice.EXIT) {
            switch (menuManager.getChoice()) {
                case Choice.MAIN_MENU:
                    menuManager.mainMenu();
                    break;
                case ADMIN_MENU:
                    Menu.showAdminMenu();
                    // TODO faire la récupération de data
                    break;
                case SUBSCRIBED_MENU:
                    Menu.showSubscribedMenu();
                    // TODO faire la récupération de data
                    break;
                case VISITOR_MENU:
                    Menu.showVisitorMenu();
                    menuManager.VisitorMenu();
                    break;
                case ADMIN_LOGIN:
                    menuManager.administratorlogin(users);
                    menuManager.setChoice(Choice.ADMIN_MENU);
                    break;
                case SUBSCRIBED_LOGIN:
                    menuManager.subscribedlogin(users);
                    menuManager.setChoice(Choice.SUBSCRIBED_MENU);
                    break;
                case VISITOR_LOGIN:
                    menuManager.newVisistor();
                    menuManager.setChoice(Choice.VISITOR_MENU);
                    break;
                case NEW_SUBSCRIPTION_MENU:
                    menuManager.createAccount();
                    menuManager.setChoice(Choice.SUBSCRIBED_MENU);
                    users.add(menuManager.getCurrentUser());
                    break;
                case CATALOGUE_MENU:
                    menuManager.catalogueMenu(this);
                    break;
                case EXIT:
                    System.exit(0);
                    break;
                default:
                    menuManager.setChoice(Choice.MAIN_MENU);
                    break;
            }
            Menu.clearScreen();

        }

        saveFile();

    }

    public Track getTrack(int trackNumber) {
        for (Track track : tracks) {
            if (track.getTrackID() == trackNumber) return track;
        }
        return null;
    }

    public Track getTrack(String trackName) {
        for (Track track : tracks) {
            if (track.getName().equals(trackName)) return track;
        }
        return null;
    }

    public Albums getAlbum(int albumNumber) {
        for (Albums album : albums) {
            if (album.getAlbumID() == albumNumber) return album;
        }
        return null;
    }

    public Albums getAlbum(String albumName) {
        for (Albums album : albums) {
            if (album.getName().equals(albumName)) return album;
        }
        return null;
    }

    public Group getGroup(int groupNumber) {
        for (Group group : groups) {
            if (group.getGroupID() == groupNumber) return group;
        }
        return null;
    }

    public Group getGroup(String groupName) {
        for (Group group : groups) {
            if (group.getName().equals(groupName)) return group;
        }
        return null;
    }

    public Solo getSolo(int soloID) {
        for (Solo solo : solos) {
            if (solo.getSoloID() == soloID) return solo;
        }
        return null;
    }

    public Solo getSolo(String soloName) {
        for (Solo solo : solos) {
            if (solo.getName().equals(soloName)) return solo;
        }
        return null;
    }

    public File getDirectory() {
        return this.directory;
    }

    private void initFile() {

        files.put("Subscribed", "user/Subscribed/");
        files.put("Administrator", "user/Administrator/");
        files.put("Tracks", "song/Tracks/");
        files.put("Albums", "song/Albums/");
        files.put("Playlist", "song/Playlist/");
        files.put("Solo", "artist/Solo/");
        files.put("Group", "artist/Group/");

        files.forEach((key, value) -> {
            System.out.println("Initializing " + key + " directory...");
            if (!new File(this.getDirectory(), value).exists()) {
                System.out.println("Creating " + key + " directory...");
                new File(this.getDirectory(), value).mkdirs();
            }
        });

    }

    private void saveFile() {
        users.forEach(user -> {
            if (user instanceof Subscribed) {
                Subscribed subscribed = (Subscribed) user;
                fileManager.getJsonManager().save(new File(this.getDirectory(), files.get("Subscribed") + subscribed.getPseudo() + ".json"), serializer.getSubscribedSerializer().serialize(subscribed));
            } else if (user instanceof Administrator) {
                Administrator administrator = (Administrator) user;
                fileManager.getJsonManager().save(new File(this.getDirectory(), files.get("Administrator") + administrator.getPseudo() + ".json"), serializer.getAdministratorSerializer().serialize(administrator));
            }
        });

        playlists.forEach(playlist -> {
            fileManager.getJsonManager().save(new File(this.getDirectory(), files.get("Playlist") + playlist.getName() + ".json"), serializer.getPlaylistSerializer().serialize(playlist));
        });
        groups.forEach(group -> {
            fileManager.getJsonManager().save(new File(this.getDirectory(), files.get("Group") + group.getName() + ".json"), serializer.getGroupSerializer().serialize(group));
        });
        solos.forEach(solo -> {
            fileManager.getJsonManager().save(new File(this.getDirectory(), files.get("Solo") + solo.getName() + ".json"), serializer.getSoloSerializer().serialize(solo));
        });
        albums.forEach(album -> {
            fileManager.getJsonManager().save(new File(this.getDirectory(), files.get("Albums") + album.getName() + ".json"), serializer.getAlbumsSerializer().serialize(album));
        });
        tracks.forEach(track -> {
            fileManager.getJsonManager().save(new File(this.getDirectory(), files.get("Tracks") + track.getName() + ".json"), serializer.getTrackSerializer().serialize(track));
        });

    }

}

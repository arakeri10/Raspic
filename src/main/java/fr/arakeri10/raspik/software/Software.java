package fr.arakeri10.raspik.software;

import fr.arakeri10.raspik.artist.Group;
import fr.arakeri10.raspik.artist.Solo;
import fr.arakeri10.raspik.data.fileManager.FileManager;
import fr.arakeri10.raspik.data.serializer.Serializer;
import fr.arakeri10.raspik.hmi.Menu;
import fr.arakeri10.raspik.ressouces.Choice;
import fr.arakeri10.raspik.songs.Albums;
import fr.arakeri10.raspik.songs.Playlist;
import fr.arakeri10.raspik.songs.Review;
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
    private ArrayList<Review> reviews;

    private MenuManager menuManager = new MenuManager();

    private FileManager fileManager = new FileManager();

    private Serializer serializer = new Serializer();

    private File directory = new File("Data");
    private HashMap<String, String> files = new HashMap<>();

    public Software() {
        this.users = new ArrayList<>();
        this.albums = new ArrayList<>();
        this.tracks = new ArrayList<>();
        this.playlists = new ArrayList<>();
        this.groups = new ArrayList<>();
        this.solos = new ArrayList<>();
        this.reviews = new ArrayList<>();

        this.users.add(new Administrator("toto@tata.com", "toto"));
        this.users.add(new Subscribed("titi@tata.com", "toto"));

        this.tracks.add(new Track("Track 1", 10, "Artist 1"));
        this.tracks.add(new Track("Track 2", 10, "Artist 2"));
        this.tracks.add(new Track("Track 3", 10, "Artist 3"));
        this.tracks.add(new Track("Track 4", 10, "Artist 4"));

        this.solos.add(new Solo("Artist 1", "Description of Artist 1"));

        this.solos.add(new Solo("Artist 2", "Description of Artist 2"));
        this.solos.add(new Solo("Artist 3", "Description of Artist 3"));
        this.groups.add(new Group("Group 1", "Description of Group 1"));
        this.groups.get(0).addMember(this.solos.get(1));
        this.groups.get(0).addMember(this.solos.get(2));

        System.out.println(this.tracks.get(0));
        System.out.println(this.tracks.get(1));

        this.albums.add(new Albums("Album 1", "Description", this.solos.get(0)));
        this.albums.get(0).addTrack(this.tracks.get(0).getName());
        this.albums.add(new Albums("Album 2", "Description", this.groups.get(0)));
        this.albums.get(1).addTrack(this.tracks.get(1).getName());
        this.albums.get(1).addTrack(this.tracks.get(2).getName());


        this.tracks.add(new Track("Track 2", 10, "Artist 2"));

        initFile();

    }

    public void run() {
        Menu.clearScreen();
        while (menuManager.getChoice() != Choice.EXIT) {
            switch (menuManager.getChoice()) {
                case MAIN_MENU:
                    menuManager.mainMenu();
                    break;
                case ADMIN_MENU:
                    Menu.showAdminMenu();
                    switch (Menu.getIntValue()) {
                        case 1:
                            // TODO manage artists
                            break;
                        case 2:
                            // TODO manage albums
                            break;
                        case 3:
                            // TODO manage tracks
                            break;
                        case 4:
                            // TODO view statistics
                            break;
                        case 5:
                            menuManager.viewAllReviews(this);
                            break;
                        case 6:
                            menuManager.setCurrentUser(null);
                            menuManager.setChoice(Choice.MAIN_MENU);
                            break;
                        default:
                            menuManager.setChoice(Choice.ADMIN_MENU);
                    }
                    break;
                case SUBSCRIBED_MENU:
                    menuManager.SubscriptionMenu(this);
                    break;
                case VISITOR_MENU:
                    Menu.showVisitorMenu();
                    menuManager.VisitorMenu();
                    break;
                case ADMIN_LOGIN:
                    menuManager.administratorlogin(users);
                    break;
                case SUBSCRIBED_LOGIN:
                    menuManager.subscribedlogin(users);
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
                case COLLABORATIVE_PLAYLIST_MENU:
                    menuManager.collaborativePlaylistMenu(this);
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

    // ==================== Recherche ====================

    public Track getTrack(int trackNumber) {
        for (Track track : tracks) {
            if (track.getTrackID() == trackNumber) return track;
        }
        return null;
    }

    public Track getTrack(String trackName) {
        for (Track track : tracks) {
            if (track.getName().equalsIgnoreCase(trackName)) return track;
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
            if (album.getName().equalsIgnoreCase(albumName)) return album;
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
            if (group.getName().equalsIgnoreCase(groupName)) return group;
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
            if (solo.getName().equalsIgnoreCase(soloName)) return solo;
        }
        return null;
    }

    // ==================== Getters ====================

    public File getDirectory() {
        return this.directory;
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public ArrayList<Albums> getAlbums() {
        return albums;
    }

    public ArrayList<Track> getTracks() {
        return tracks;
    }

    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }

    public ArrayList<Group> getGroups() {
        return groups;
    }

    public ArrayList<Solo> getSolos() {
        return solos;
    }

    public ArrayList<Review> getReviews() {
        return reviews;
    }

    public Serializer getSerializer() {
        return serializer;
    }

    public FileManager getFileManager() {
        return fileManager;
    }

    public HashMap<String, String> getFiles() {
        return files;
    }

    // ==================== Init & Save ====================

    private void initFile() {
        files.put("Subscribed", "user/Subscribed/");
        files.put("Administrator", "user/Administrator/");
        files.put("Tracks", "song/Tracks/");
        files.put("Albums", "song/Albums/");
        files.put("Playlist", "song/Playlist/");
        files.put("Solo", "artist/Solo/");
        files.put("Group", "artist/Group/");
        files.put("Reviews", "song/Reviews/");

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
                fileManager.getJsonManager().save(
                        new File(this.getDirectory(), files.get("Subscribed") + subscribed.getPseudo() + ".json"),
                        serializer.getSubscribedSerializer().serialize(subscribed));
            } else if (user instanceof Administrator) {
                Administrator administrator = (Administrator) user;
                fileManager.getJsonManager().save(
                        new File(this.getDirectory(), files.get("Administrator") + administrator.getPseudo() + ".json"),
                        serializer.getAdministratorSerializer().serialize(administrator));
            }
        });

        playlists.forEach(playlist -> {
            fileManager.getJsonManager().save(
                    new File(this.getDirectory(), files.get("Playlist") + playlist.getName() + ".json"),
                    serializer.getPlaylistSerializer().serialize(playlist));
        });
        groups.forEach(group -> {
            fileManager.getJsonManager().save(
                    new File(this.getDirectory(), files.get("Group") + group.getName() + ".json"),
                    serializer.getGroupSerializer().serialize(group));
        });
        solos.forEach(solo -> {
            fileManager.getJsonManager().save(
                    new File(this.getDirectory(), files.get("Solo") + solo.getName() + ".json"),
                    serializer.getSoloSerializer().serialize(solo));
        });
        albums.forEach(album -> {
            fileManager.getJsonManager().save(
                    new File(this.getDirectory(), files.get("Albums") + album.getName() + ".json"),
                    serializer.getAlbumsSerializer().serialize(album));
        });
        tracks.forEach(track -> {
            fileManager.getJsonManager().save(
                    new File(this.getDirectory(), files.get("Tracks") + track.getName() + ".json"),
                    serializer.getTrackSerializer().serialize(track));
        });
        reviews.forEach(review -> {
            fileManager.getJsonManager().save(
                    new File(this.getDirectory(), files.get("Reviews") + review.getId() + ".json"),
                    serializer.getReviewSerializer().serialize(review));
        });
    }

    private void loadFile() {
        // TODO load file
    }
}

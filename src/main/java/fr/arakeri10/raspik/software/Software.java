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

/**
 * Classe principale du programme.
 * Gère les données (utilisateurs, albums, tracks, playlists, artistes, reviews),
 * le chargement/sauvegarde des fichiers et la navigation via MenuManager.
 */
public class Software {

    /** Liste des utilisateurs (administrateurs + abonnés) */
    private ArrayList<User> users;

    /** Liste des albums */
    private ArrayList<Albums> albums;

    /** Liste des morceaux */
    private ArrayList<Track> tracks;

    /** Liste des playlists */
    private ArrayList<Playlist> playlists;

    /** Liste des groupes */
    private ArrayList<Group> groups;

    /** Liste des artistes solo */
    private ArrayList<Solo> solos;

    /** Liste des avis */
    private ArrayList<Review> reviews;

    /** Gestionnaire des menus */
    private MenuManager menuManager = new MenuManager();

    /** Gestionnaire des fichiers JSON */
    private FileManager fileManager = new FileManager();

    /** Sérialise/désérialise toutes les entités */
    private Serializer serializer = new Serializer();

    /** Répertoire racine des données */
    private File directory = new File("Data");

    /** Mapping logique → dossier */
    private HashMap<String, String> files = new HashMap<>();

    /**
     * Constructeur.
     * Initialise les listes, crée les dossiers, charge les fichiers
     * et ajoute des données par défaut si nécessaire.
     */
    public Software() {
        this.users = new ArrayList<>();
        this.albums = new ArrayList<>();
        this.tracks = new ArrayList<>();
        this.playlists = new ArrayList<>();
        this.groups = new ArrayList<>();
        this.solos = new ArrayList<>();
        this.reviews = new ArrayList<>();

        initFile();
        loadFile();

        // Données par défaut si aucune donnée chargée
        if (users.isEmpty()) {
            this.users.add(new Administrator("toto@tata.com", "toto"));
            this.users.add(new Subscribed("titi@tata.com", "toto"));
        }
        if (tracks.isEmpty()) {
            Solo artist1 = new Solo("Artist 1", "Description of Artist 1");
            Solo artist2 = new Solo("Artist 2", "Description of Artist 2");
            Solo artist3 = new Solo("Artist 3", "Description of Artist 3");
            this.solos.add(artist1);
            this.solos.add(artist2);
            this.solos.add(artist3);

            Group group1 = new Group("Group 1", "Description of Group 1");
            group1.addMember(artist2);
            group1.addMember(artist3);
            this.groups.add(group1);

            Track t1 = new Track("Track 1", 180, "Artist 1");
            Track t2 = new Track("Track 2", 210, "Artist 2");
            Track t3 = new Track("Track 3", 195, "Artist 3");
            Track t4 = new Track("Track 4", 240, "Artist 1");
            this.tracks.add(t1);
            this.tracks.add(t2);
            this.tracks.add(t3);
            this.tracks.add(t4);

            Albums album1 = new Albums("Album 1", "First album", artist1);
            album1.addTrack(t1.getName());
            album1.addTrack(t4.getName());
            artist1.getAlbums().add(album1);

            Albums album2 = new Albums("Album 2", "Group album", group1);
            album2.addTrack(t2.getName());
            album2.addTrack(t3.getName());

            this.albums.add(album1);
            this.albums.add(album2);
        }
    }

    /**
     * Lance le programme.
     * Boucle principale qui affiche les menus et réagit aux choix de l'utilisateur.
     * Sauvegarde les données avant de quitter.
     */
    public void run() {
        Menu.clearScreen();
        while (menuManager.getChoice() != Choice.EXIT) {
            switch (menuManager.getChoice()) {
                case MAIN_MENU -> menuManager.mainMenu();
                case ADMIN_MENU -> menuManager.adminMenu(this);
                case SUBSCRIBED_MENU -> menuManager.subscriptionMenu(this);
                case VISITOR_MENU -> menuManager.visitorMenu();
                case ADMIN_LOGIN -> menuManager.administratorlogin(users);
                case SUBSCRIBED_LOGIN -> menuManager.subscribedlogin(users);
                case VISITOR_LOGIN -> {
                    menuManager.newVisitor();
                    menuManager.setChoice(Choice.VISITOR_MENU);
                }
                case NEW_SUBSCRIPTION_MENU -> {
                    menuManager.createAccount();
                    if (menuManager.getCurrentUser() != null) {
                        users.add(menuManager.getCurrentUser());
                        menuManager.setChoice(Choice.SUBSCRIBED_MENU);
                    } else {
                        menuManager.setChoice(Choice.MAIN_MENU);
                    }
                }
                case CATALOGUE_MENU -> menuManager.catalogueMenu(this);
                case COLLABORATIVE_PLAYLIST_MENU -> menuManager.collaborativePlaylistMenu(this);
                case EXIT -> {}
                default -> menuManager.setChoice(Choice.MAIN_MENU);
            }
        }
        saveFile();
        System.out.println("Goodbye! Data saved.");
    }

    // ==================== Recherche ====================

    /** Recherche un track par ID. */
    public Track getTrack(int trackNumber) {
        for (Track track : tracks)
            if (track.getTrackID() == trackNumber) return track;
        return null;
    }

    /** Recherche un track par nom. */
    public Track getTrack(String trackName) {
        for (Track track : tracks)
            if (track.getName().equalsIgnoreCase(trackName)) return track;
        return null;
    }

    /** Recherche un album par ID. */
    public Albums getAlbum(int albumNumber) {
        for (Albums album : albums)
            if (album.getAlbumID() == albumNumber) return album;
        return null;
    }

    /** Recherche un album par nom. */
    public Albums getAlbum(String albumName) {
        for (Albums album : albums)
            if (album.getName().equalsIgnoreCase(albumName)) return album;
        return null;
    }

    /** Recherche un groupe par ID. */
    public Group getGroup(int groupNumber) {
        for (Group group : groups)
            if (group.getGroupID() == groupNumber) return group;
        return null;
    }

    /** Recherche un groupe par nom. */
    public Group getGroup(String groupName) {
        for (Group group : groups)
            if (group.getName().equalsIgnoreCase(groupName)) return group;
        return null;
    }

    /** Recherche un artiste solo par ID. */
    public Solo getSolo(int soloID) {
        for (Solo solo : solos)
            if (solo.getSoloID() == soloID) return solo;
        return null;
    }

    /** Recherche un artiste solo par nom. */
    public Solo getSolo(String soloName) {
        for (Solo solo : solos)
            if (solo.getName().equalsIgnoreCase(soloName)) return solo;
        return null;
    }

    // ==================== Getters ====================

    public File getDirectory() { return this.directory; }
    public ArrayList<User> getUsers() { return users; }
    public ArrayList<Albums> getAlbums() { return albums; }
    public ArrayList<Track> getTracks() { return tracks; }
    public ArrayList<Playlist> getPlaylists() { return playlists; }
    public ArrayList<Group> getGroups() { return groups; }
    public ArrayList<Solo> getSolos() { return solos; }
    public ArrayList<Review> getReviews() { return reviews; }
    public Serializer getSerializer() { return serializer; }
    public FileManager getFileManager() { return fileManager; }
    public HashMap<String, String> getFiles() { return files; }

    // ==================== Init, Load, Save ====================

    /**
     * Initialise la structure des dossiers utilisés pour stocker les données.
     * Crée les dossiers manquants.
     */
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
            File dir = new File(this.directory, value);
            if (!dir.exists()) dir.mkdirs();
        });
    }

    /**
     * Charge toutes les données depuis les fichiers JSON.
     * Recharge les artistes, groupes, tracks, albums, playlists, reviews et utilisateurs.
     * Synchronise ensuite les compteurs d'ID.
     */
    private void loadFile() {
        // Chargement des artistes solo
        File soloDir = new File(directory, files.get("Solo"));
        File[] soloFiles = soloDir.listFiles((d, name) -> name.endsWith(".json"));
        if (soloFiles != null) {
            for (File f : soloFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Solo solo = serializer.getSoloSerializer().deserialize(json);
                    if (solo != null) solos.add(solo);
                }
            }
        }

        // Chargement des groupes
        File groupDir = new File(directory, files.get("Group"));
        File[] groupFiles = groupDir.listFiles((d, name) -> name.endsWith(".json"));
        if (groupFiles != null) {
            for (File f : groupFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Group group = serializer.getGroupSerializer().deserialize(json);
                    if (group != null) groups.add(group);
                }
            }
        }

        // Chargement des tracks
        File tracksDir = new File(directory, files.get("Tracks"));
        File[] trackFiles = tracksDir.listFiles((d, name) -> name.endsWith(".json"));
        if (trackFiles != null) {
            for (File f : trackFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Track track = serializer.getTrackSerializer().deserialize(json);
                    if (track != null) tracks.add(track);
                }
            }
        }

        // Chargement des albums
        File albumsDir = new File(directory, files.get("Albums"));
        File[] albumFiles = albumsDir.listFiles((d, name) -> name.endsWith(".json"));
        if (albumFiles != null) {
            for (File f : albumFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Albums album = serializer.getAlbumsSerializer().deserialize(json);
                    if (album != null) albums.add(album);
                }
            }
        }

        // Chargement des playlists
        File playlistDir = new File(directory, files.get("Playlist"));
        File[] playlistFiles = playlistDir.listFiles((d, name) -> name.endsWith(".json"));
        if (playlistFiles != null) {
            for (File f : playlistFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Playlist playlist = serializer.getPlaylistSerializer().deserialize(json);
                    if (playlist != null) playlists.add(playlist);
                }
            }
        }

        // Chargement des reviews
        File reviewDir = new File(directory, files.get("Reviews"));
        File[] reviewFiles = reviewDir.listFiles((d, name) -> name.endsWith(".json"));
        if (reviewFiles != null) {
            for (File f : reviewFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Review review = serializer.getReviewSerializer().deserialize(json);
                    if (review != null) reviews.add(review);
                }
            }
        }

        // Chargement des administrateurs
        File adminDir = new File(directory, files.get("Administrator"));
        File[] adminFiles = adminDir.listFiles((d, name) -> name.endsWith(".json"));
        if (adminFiles != null) {
            for (File f : adminFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Administrator admin = serializer.getAdministratorSerializer().deserialize(json);
                    if (admin != null) users.add(admin);
                }
            }
        }

        // Chargement des abonnés
        File subDir = new File(directory, files.get("Subscribed"));
        File[] subFiles = subDir.listFiles((d, name) -> name.endsWith(".json"));
        if (subFiles != null) {
            for (File f : subFiles) {
                String json = fileManager.getJsonManager().loadContent(f);
                if (!json.isBlank()) {
                    Subscribed sub = serializer.getSubscribedSerializer().deserialize(json);
                    if (sub != null) users.add(sub);
                }
            }
        }

        // Synchronisation des compteurs d'ID
        Track.syncCounter(tracks);
        Albums.syncCounter(albums);
        Playlist.syncCounter(playlists);
        Review.syncCounter(reviews);
        Solo.syncCounter(solos);
        Group.syncCounter(groups);
        User.syncCounter(users);

        if (!users.isEmpty() || !tracks.isEmpty())
            System.out.println("[LOAD] Data loaded from disk (" + users.size() + " users, " + tracks.size() + " tracks, " + albums.size() + " albums).");
    }

    /**
     * Sauvegarde toutes les données dans leurs fichiers JSON respectifs.
     */
    private void saveFile() {
        users.forEach(user -> {
            if (user instanceof Subscribed sub) {
                fileManager.getJsonManager().save(
                        new File(directory, files.get("Subscribed") + sub.getPseudo() + ".json"),
                        serializer.getSubscribedSerializer().serialize(sub));
            } else if (user instanceof Administrator admin) {
                fileManager.getJsonManager().save(
                        new File(directory, files.get("Administrator") + admin.getPseudo() + ".json"),
                        serializer.getAdministratorSerializer().serialize(admin));
            }
        });
        playlists.forEach(p -> fileManager.getJsonManager().save(
                new File(directory, files.get("Playlist") + p.getName() + ".json"),
                serializer.getPlaylistSerializer().serialize(p)));
        groups.forEach(g -> fileManager.getJsonManager().save(
                new File(directory, files.get("Group") + g.getName() + ".json"),
                serializer.getGroupSerializer().serialize(g)));
        solos.forEach(s -> fileManager.getJsonManager().save(
                new File(directory, files.get("Solo") + s.getName() + ".json"),
                serializer.getSoloSerializer().serialize(s)));
        albums.forEach(a -> fileManager.getJsonManager().save(
                new File(directory, files.get("Albums") + a.getName() + ".json"),
                serializer.getAlbumsSerializer().serialize(a)));
        tracks.forEach(t -> fileManager.getJsonManager().save(
                new File(directory, files.get("Tracks") + t.getName() + ".json"),
                serializer.getTrackSerializer().serialize(t)));
        reviews.forEach(r -> fileManager.getJsonManager().save(
                new File(directory, files.get("Reviews") + r.getId() + ".json"),
                serializer.getReviewSerializer().serialize(r)));
    }
}

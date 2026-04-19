package fr.arakeri10.raspik.playlist;

import java.util.ArrayList;

/**
 * Représente une playlist musicale.
 * Une playlist peut être collaborative ou non, et possède une liste d'auteurs
 * autorisés à la modifier ainsi qu'une liste de titres.
 */
public class Playlist {

    /** Compteur statique pour générer les identifiants uniques */
    private static int playlistID = 0;

    /** Identifiant unique de la playlist */
    private final int id;

    /** Nom de la playlist */
    private String name;

    /** Description de la playlist */
    private String description;

    /** Liste des auteurs autorisés à modifier la playlist */
    private ArrayList<Integer> author;

    /** Indique si la playlist est collaborative */
    private boolean collaborative;

    /** Liste des titres présents dans la playlist */
    private ArrayList<String> tracks;

    /**
     * Constructeur pour une playlist non collaborative.
     *
     * @param name nom de la playlist
     * @param description description de la playlist
     * @param author identifiant de l'auteur principal
     */
    public Playlist(String name, String description, int author) {
        this.name = name;
        this.description = description;
        this.author = new ArrayList<>();
        this.author.add(author);
        this.tracks = new ArrayList<>();
        this.collaborative = false;
        this.id = playlistID++;
    }

    /**
     * Constructeur pour une playlist collaborative ou non.
     *
     * @param name nom de la playlist
     * @param description description de la playlist
     * @param author identifiant de l'auteur principal
     * @param collaborative true si collaborative
     */
    public Playlist(String name, String description, int author, boolean collaborative) {
        this.name = name;
        this.description = description;
        this.author = new ArrayList<>();
        this.author.add(author);
        this.tracks = new ArrayList<>();
        this.collaborative = collaborative;
        this.id = playlistID++;
    }

    /**
     * Ajoute un titre si l'utilisateur est autorisé.
     *
     * @param track nom du morceau
     * @param authorID identifiant de l'auteur
     */
    public void addTrack(String track, int authorID) {
        if (!this.author.contains(authorID)) return;
        if (!this.tracks.contains(track)) this.tracks.add(track);
    }

    /**
     * Ajoute un titre sans contrôle (playlist collaborative).
     *
     * @param track nom du morceau
     * @param author auteur (non utilisé)
     */
    public void addTrack(String track, String author) {
        if (!this.tracks.contains(track)) this.tracks.add(track);
    }

    /**
     * Supprime un titre si l'utilisateur est autorisé.
     *
     * @param track nom du morceau
     * @param authorID identifiant de l'auteur
     */
    public void removeTrack(String track, int authorID) {
        if (!this.author.contains(authorID)) return;
        this.tracks.remove(track);
    }

    /**
     * Supprime un titre sans contrôle (playlist collaborative).
     *
     * @param track nom du morceau
     * @param author auteur (non utilisé)
     */
    public void removeTrack(String track, String author) {
        this.tracks.remove(track);
    }

    /** @return nom de la playlist */
    public String getName() { return name; }

    /** Modifie le nom de la playlist */
    public void setName(String name) { this.name = name; }

    /** @return description de la playlist */
    public String getDescription() { return description; }

    /** Modifie la description */
    public void setDescription(String description) { this.description = description; }

    /** @return liste des auteurs */
    public ArrayList<Integer> getAuthor() { return author; }

    /** @return liste des titres */
    public ArrayList<String> getTracks() { return tracks; }

    /** @return true si collaborative */
    public boolean isCollaborative() { return collaborative; }

    /** Modifie le mode collaboratif */
    public void setCollaborative(boolean collaborative) { this.collaborative = collaborative; }

    /**
     * Ajoute un auteur supplémentaire.
     *
     * @param authorID identifiant de l'auteur
     */
    public void addAuthor(int authorID) {
        if (!this.author.contains(authorID)) this.author.add(authorID);
    }

    /**
     * Supprime un auteur (sauf l'auteur principal).
     *
     * @param authorID identifiant de l'auteur
     */
    public void removeAuthor(int authorID) {
        if (this.author.indexOf(authorID) > 0)
            this.author.remove(Integer.valueOf(authorID));
    }

    /**
     * Vérifie si un utilisateur est auteur de la playlist.
     *
     * @param userID identifiant de l'utilisateur
     * @return true si auteur
     */
    public boolean isAuthor(int userID) {
        return this.author.contains(userID);
    }

    /** @return identifiant unique de la playlist */
    public int getId() { return id; }

    /**
     * Synchronise le compteur d'identifiants après chargement depuis les fichiers.
     *
     * @param loaded playlists chargées
     */
    public static void syncCounter(ArrayList<Playlist> loaded) {
        int max = -1;
        for (Playlist p : loaded) {
            if (p.id > max) max = p.id;
        }
        playlistID = max + 1;
    }

    /**
     * Représentation textuelle simple de la playlist.
     */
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

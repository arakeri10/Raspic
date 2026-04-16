package fr.arakeri10.raspik.playlist;

import java.util.ArrayList;

public class Playlist {

    /* Attributs de notre classe Playlist */
    private static int playlistID = 0;            /* Compteur du nombre d'identifiants créés */
    private final int id;                         /* Identifiant unique de la playlist */

    private String name;                          /* Nom de la playlist */
    private String description;                   /* Description de la playlist */

    private ArrayList<Integer> author;            /* Liste des auteurs pouvant modifier la playlist */
    private boolean collaborative;                /* Indique si la playlist est collaborative */

    private ArrayList<String> tracks;             /* Liste des titres présents dans la playlist */

    /* Constructeur : création d'une playlist non collaborative avec un auteur */
    public Playlist(String name, String description, int author) {
        this.name = name;
        this.description = description;
        this.author = new ArrayList<>();
        this.author.add(author);                  /* Ajout de l'auteur principal */
        this.tracks = new ArrayList<>();
        this.collaborative = false;               /* Playlist non collaborative par défaut */
        this.id = playlistID;
        playlistID++;
    }

    /* Constructeur : création d'une playlist collaborative ou non */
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

    /* Ajout d'un titre (version avec contrôle d'auteur) */
    public void addTrack(String track, int authorID) {
        if (!this.author.contains(authorID)) return;      /* Seuls les auteurs peuvent ajouter */
        if (!this.tracks.contains(track)) this.tracks.add(track);
    }

    /* Ajout d'un titre sans contrôle (playlist collaborative) */
    public void addTrack(String track, String author) {
        if (!this.tracks.contains(track)) this.tracks.add(track);
    }

    /* Suppression d'un titre (avec contrôle d'auteur) */
    public void removeTrack(String track, int authorID) {
        if (!this.author.contains(authorID)) return;
        this.tracks.remove(track);
    }

    /* Suppression d'un titre sans contrôle */
    public void removeTrack(String track, String author) {
        this.tracks.remove(track);
    }

    /* Récupération des valeurs des attributs */
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ArrayList<Integer> getAuthor() { return author; }
    public ArrayList<String> getTracks() { return tracks; }

    public boolean isCollaborative() { return collaborative; }
    public void setCollaborative(boolean collaborative) { this.collaborative = collaborative; }

    /* Ajout d'un auteur supplémentaire */
    public void addAuthor(int authorID) {
        if (!this.author.contains(authorID)) this.author.add(authorID);
    }

    /* Suppression d'un auteur (sauf l'auteur principal) */
    public void removeAuthor(int authorID) {
        if (this.author.indexOf(authorID) > 0) {          /* On ne supprime pas l'auteur principal */
            this.author.remove(Integer.valueOf(authorID));
        }
    }

    /* Suppression d'un auteur via une chaîne (rarement utilisé) */
    public void removeAuthor(String author) {
        this.author.remove(author);
    }

    /* Vérifie si un utilisateur est auteur de la playlist */
    public boolean isAuthor(int userID) {
        return this.author.contains(userID);
    }

    /* Récupération de l'identifiant unique */
    public int getId() { return id; }

    /* Synchronisation du compteur d'identifiants après le chargement des playlists depuis la liste des playlists */
    public static void syncCounter(ArrayList<Playlist> loaded) {
        int max = -1;
        for (Playlist p : loaded) {                       /* On cherche l'identifiant le plus grand dans notre liste de playlists chargées */
            if (p.id > max) max = p.id;
        }
        playlistID = max + 1;                             /* Le prochain identifiant sera le plus grand existant dans la liste avant création de la nouvelle playlist + 1 */
    }

    /* Affichage des données principales de la playlist */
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

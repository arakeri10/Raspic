package fr.arakeri10.raspik.songs;

import fr.arakeri10.raspik.artist.Group;
import fr.arakeri10.raspik.artist.Solo;

import java.util.ArrayList;

/**
 * Représente un album musical.
 * Un album peut être associé soit à un artiste solo, soit à un groupe.
 * Contient un identifiant unique, un nom, une description et une liste de titres.
 */
public class Albums {

    /** Compteur statique utilisé pour générer les identifiants uniques */
    private static int albumID = 0;

    /** Identifiant unique de l'album */
    private final int id;

    /** Nom de l'album */
    private String name;

    /** Description de l'album */
    private String description;

    /** Artiste solo associé (si applicable) */
    private Solo artist;

    /** Groupe associé (si applicable) */
    private Group group;

    /** Liste des titres présents dans l'album */
    private ArrayList<String> tracks;

    /**
     * Constructeur par défaut.
     * Crée un album vide sans artiste ni groupe.
     */
    public Albums() {
        this.name = "None";
        this.description = "None";
        this.artist = null;
        this.group = null;
        this.tracks = new ArrayList<>();
        this.id = albumID++;
    }

    /**
     * Constructeur pour un album créé par un artiste solo.
     *
     * @param name nom de l'album
     * @param description description de l'album
     * @param artist artiste solo associé
     */
    public Albums(String name, String description, Solo artist) {
        this.name = name;
        this.description = description;
        this.artist = artist;
        this.group = null;
        this.tracks = new ArrayList<>();
        this.id = albumID++;
    }

    /**
     * Constructeur pour un album créé par un groupe.
     *
     * @param name nom de l'album
     * @param description description de l'album
     * @param group groupe associé
     */
    public Albums(String name, String description, Group group) {
        this.name = name;
        this.description = description;
        this.group = group;
        this.artist = null;
        this.tracks = new ArrayList<>();
        this.id = albumID++;
    }

    /** @return nom de l'album */
    public String getName() { return name; }

    /** @return description de l'album */
    public String getDescription() { return description; }

    /** @return artiste solo associé ou null */
    public Solo getArtist() { return artist; }

    /** @return groupe associé ou null */
    public Group getGroup() { return group; }

    /** @return liste des titres de l'album */
    public ArrayList<String> getTracks() { return tracks; }

    /**
     * Ajoute un titre à l'album.
     * Ne l'ajoute pas si le titre est déjà présent.
     *
     * @param track nom du morceau
     */
    public void addTrack(String track) {
        if (!this.tracks.contains(track)) this.tracks.add(track);
    }

    /**
     * Supprime un titre de l'album.
     *
     * @param track nom du morceau à retirer
     */
    public void removeTrack(String track) {
        this.tracks.remove(track);
    }

    /**
     * Retourne une représentation textuelle simple de l'album.
     */
    @Override
    public String toString() {
        return "Album: " + this.name +
                " | Artist: " + (artist != null ? artist.getName() :
                                 group != null ? group.getName() : "?") +
                " | Description: " + this.description;
    }

    /** @return identifiant unique de l'album */
    public int getAlbumID() { return id; }

    /**
     * Synchronise le compteur d'identifiants après chargement depuis les fichiers.
     * Permet d'éviter les doublons d'ID lors de la création de nouveaux albums.
     *
     * @param loaded liste des albums chargés
     */
    public static void syncCounter(ArrayList<Albums> loaded) {
        int max = -1;
        for (Albums a : loaded) {
            if (a.id > max) max = a.id;
        }
        albumID = max + 1;
    }
}

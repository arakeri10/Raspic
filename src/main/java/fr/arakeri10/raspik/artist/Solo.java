package fr.arakeri10.raspik.artist;

import fr.arakeri10.raspik.songs.Albums;
import fr.arakeri10.raspik.songs.Track;

import java.util.ArrayList;

/**
 * Représente un artiste solo.
 * Un artiste possède un identifiant unique, un nom, une description,
 * ainsi qu'une liste d'albums et de morceaux.
 */
public class Solo {

    /** Compteur utilisé pour générer les identifiants uniques des artistes solo */
    private static int soloID = 0;

    /** Identifiant unique de l'artiste solo */
    private final int id;

    /** Nom de l'artiste solo */
    private String name;

    /** Description de l'artiste solo */
    private String description;

    /** Liste des albums de l'artiste solo */
    private transient ArrayList<Albums> albums;

    /** Liste des morceaux de l'artiste solo */
    private ArrayList<Track> tracks;

    /**
     * Constructeur principal.
     * Pour créer un artiste solo, un nom et une description sont obligatoires.
     *
     * @param name Nom de l'artiste
     * @param description Description de l'artiste
     */
    public Solo(String name, String description) {
        this.name = name;
        this.description = description;
        this.albums = new ArrayList<>();
        this.tracks = new ArrayList<>();
        this.id = soloID;
        soloID++;
    }

    /**
     * Constructeur alternatif.
     * Permet de créer un artiste solo uniquement avec un nom.
     * La description est alors définie par défaut.
     *
     * @param name Nom de l'artiste
     */
    public Solo(String name) {
        this.name = name;
        this.description = "None";   // Description par défaut
        this.albums = new ArrayList<>();
        this.tracks = new ArrayList<>();
        this.id = soloID;
        soloID++;
    }

    /**
     * Retourne le nom de l'artiste solo.
     *
     * @return Nom de l'artiste
     */
    public String getName() { return name; }

    /**
     * Retourne la description de l'artiste solo.
     *
     * @return Description de l'artiste
     */
    public String getDescription() { return description; }

    /**
     * Retourne la liste des albums de l'artiste solo.
     *
     * @return Liste des albums
     */
    public ArrayList<Albums> getAlbums() {
        if (albums == null) albums = new ArrayList<>();
        return albums;
    }

    /**
     * Retourne la liste des morceaux de l'artiste solo.
     *
     * @return Liste des morceaux
     */
    public ArrayList<Track> getTracks() { return tracks; }

    /**
     * Retourne la valeur actuelle du compteur d'identifiants.
     *
     * @return Valeur du compteur soloID
     */
    public static int getSoloID() { return soloID; }

    /**
     * Retourne l'identifiant unique de l'artiste solo.
     *
     * @return Identifiant de l'artiste
     */
    public int getId() { return id; }

    /**
     * Met à jour le compteur d'identifiants après chargement d'une liste d'artistes.
     * Permet d'éviter les doublons lors de la création de nouveaux artistes.
     *
     * @param loaded Liste des artistes solo déjà chargés
     */
    public static void syncCounter(ArrayList<Solo> loaded) {
        int max = -1;
        for (Solo s : loaded) {   // On cherche l'identifiant le plus grand dans la liste
            if (s.id > max) max = s.id;
        }
        soloID = max + 1;         // Le prochain artiste aura un identifiant supérieur
    }

    /**
     * Retourne une représentation textuelle de l'artiste solo.
     *
     * @return Informations de l'artiste solo
     */
    @Override
    public String toString() {
        return "Solo{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", albums=" + albums +
                ", tracks=" + tracks +
                '}';
    }
}

package fr.arakeri10.raspik.songs;

/* Importation des classes nécessaires pour gérer les artistes */
import fr.arakeri10.raspik.artist.Group;   /* Importation de la classe Group (groupe musical) */
import fr.arakeri10.raspik.artist.Solo;    /* Importation de la classe Solo (artiste solo) */

import java.util.ArrayList;                /* Importation de la classe ArrayList pour stocker les titres */

public class Albums {

    /* Attributs de notre classe Albums */
    private static int albumID = 0;              /* Compteur du nombre d'identifiants créés */
    private final int id;                        /* Identifiant unique de l'album */

    private String name;                         /* Nom de l'album */
    private String description;                  /* Description de l'album */

    private Solo artist;                         /* Artiste solo ayant créé l'album  */
    private Group group;                         /* Groupe ayant créé l'album */

    private ArrayList<String> tracks;            /* Liste des titres présents dans l'album */

    /* Constructeur par défaut */
    public Albums() {
        this.name = "None";
        this.description = "None";
        this.artist = null;
        this.group = null;
        this.tracks = new ArrayList<>();
        this.id = albumID;
        albumID++;
    }

    /* Constructeur : création d'un album associé à un artiste solo */
    public Albums(String name, String description, Solo artist) {
        this.name = name;
        this.description = description;
        this.artist = artist;
        this.group = null;                       /* Pas de groupe si un artiste solo est défini */
        this.tracks = new ArrayList<>();
        this.id = albumID;
        albumID++;
    }

    /* Constructeur : création d'un album associé à un groupe */
    public Albums(String name, String description, Group group) {
        this.name = name;
        this.description = description;
        this.group = group;
        this.artist = null;                      /* Pas d'artiste solo si un groupe est défini */
        this.tracks = new ArrayList<>();
        this.id = albumID;
        albumID++;
    }

    /* Récupération des valeurs des attributs de l'album */
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Solo getArtist() { return artist; }
    public Group getGroup() { return group; }
    public ArrayList<String> getTracks() { return tracks; }

    /* Ajout d'un titre dans la liste des morceaux de l'album */
    public void addTrack(String track) {
        if (!this.tracks.contains(track)) this.tracks.add(track);   /* Vérifie qu'on n'ajoute pas 2 fois la même chanson */
    }

    /* Suppression d'un titre de l'album */
    public void removeTrack(String track) {
        this.tracks.remove(track);
    }

    /* Affichage des données principales de l'album */
    @Override
    public String toString() {
        return "Album: " + this.name +
                " | Artist: " + (artist != null ? artist.getName() :
                                 group != null ? group.getName() : "?") +
                " | Description: " + this.description;
    }

    /* Récupération de l'identifiant unique de l'album */
    public int getAlbumID() {
        return id;
    }

   /* Synchronisation du compteur d'identifiants après le chargement des albums depuis la liste des albums */
public static void syncCounter(ArrayList<Albums> loaded) {
    int max = -1;
    for (Albums a : loaded) {                 /* On cherche l'identifiant le plus grand dans notre liste d'albums chargés */
        if (a.id > max) max = a.id;
    }
    albumID = max + 1;                        /* Le prochain album qui sera créé aura comme identifiant unique
                                                 le plus grand existant dans la liste avant création du nouvel album + 1. */
}
}

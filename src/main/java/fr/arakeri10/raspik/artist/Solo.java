package fr.arakeri10.raspik.artist;

import fr.arakeri10.raspik.songs.Albums;
import fr.arakeri10.raspik.songs.Track;

import java.util.ArrayList;

public class Solo {
    /* Attributs de notre classe Solo */
    private static int soloID = 0;                   /* Compteur du nombre d'identifiants crée */
    private final int id;                            /* Identifiant de l'artiste solo */

    private String name;                             /* Nom de l'artiste solo */
    private String description;                      /* Description de l'artisite solo */

    private ArrayList<Albums> albums;                /* Liste des albums de l'artiste solo */
    private ArrayList<Track> tracks;                 /* Liste des chansons de l'artiste solo */

    /* Constructeur : Pour créer un artiste, on a besoin obligatoirement d'un nom et d'une description */
    public Solo(String name, String description) {
        this.name = name;
        this.description = description;
        this.albums = new ArrayList<>();
        this.tracks = new ArrayList<>();
        this.id = soloID;
        soloID++;
    }

     /* Constructeur par défaut : Pour créer un artiste, on a besoin obligatoirement d'un nom  */
    public Solo(String name) {
        this.name = name;
        this.description = "None";                       /* Description par défaut */
        this.albums = new ArrayList<>();
        this.tracks = new ArrayList<>();
        this.id = soloID;
        soloID++;
    }
    
    /* Récupération de la valeur des attributs de notre artiste solo */
    public String getName() { return name; }
    public String getDescription() { return description; }
    public ArrayList<Albums> getAlbums() { return albums; }
    public ArrayList<Track> getTracks() { return tracks; }

    public static int getSoloID() { return soloID; }

    public int getId() { return id; }

    /* Synchronisation du compteur d'identifiants après le chargement des artistes depuis la liste des artistes solos */
    public static void syncCounter(ArrayList<Solo> loaded) {
        int max = -1;
        for (Solo s : loaded) {                        /* On cherche l'identifiant le plus grand étant dans notre liste d'artistes solos chargés */
            if (s.id > max) max = s.id;
        }
        soloID = max + 1;                              /* Le prochain artiste qui sera créer, donc chargé dans la liste aura comme identifiant unique 
                                                          le plus grand existant dans la liste avant création du nouvel artiste solo + 1.*/
    }

    /*Affichage de toutes les données de l'artiste solo */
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

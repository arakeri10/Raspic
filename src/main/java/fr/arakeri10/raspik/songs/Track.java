package fr.arakeri10.raspik.songs;

import java.util.ArrayList;

public class Track {

    /* Attributs de notre classe Track */
    private static int trackID = 0;              /* Compteur du nombre d'identifiants créés */
    private final int tid;                       /* Identifiant unique du morceau */

    private final String name;                   /* Nom du morceau */
    private final int duration;                  /* Durée du morceau en secondes */
    private final String artist;                 /* Nom de l'artiste (si renseigné) */

    /* Constructeur : Pour créer un morceau, on a besoin obligatoirement d'un nom, d'une durée et d'un artiste */
    public Track(String name, int duration, String artist) {
        this.name = name;
        this.duration = duration;
        this.artist = artist;
        this.tid = trackID;
        trackID++;
    }
    
    /* Constructeur par défaut : Pour créer un morceau, on a besoin obligatoirement d'un nom et d'une durée */
    public Track(String name, int duration) {
        this.name = name;
        this.duration = duration;
        this.artist = null;                 /* Aucun artiste renseigné */
        this.tid = trackID;
        trackID++;
    }

    /* Lecture du morceau */
    public void play() {
        System.out.println("Track " + this.name + " (ID: " + tid + ") is playing.");
        try {
            Thread.sleep(duration * 1000L);    /* Pause du programme pendant la durée du morceau*
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /* Récupération des valeurs des attributs du morceau */
    public String getName() { return name; }
    public int getDuration() { return duration; }

    public String getArtist() {
        if (artist == null) return "";          /* Si aucun artiste, on retourne une chaîne vide */
        return artist;
    }

    public int getTrackID() { return tid; }

    /**
     * Synchronise le compteur statique au max(tid) + 1 trouvé dans la liste chargée.
     * À appeler après loadFile().
     */
    public static void syncCounter(ArrayList<Track> loaded) {
        int max = -1;
        for (Track t : loaded) {                /* On cherche l'identifiant le plus grand dans notre liste de morceaux chargés */
            if (t.tid > max) max = t.tid;
        }
        trackID = max + 1;                      /* Le prochain morceau créé aura comme identifiant unique
                                                   le plus grand existant dans la liste avant création du nouveau morceau + 1 */
    }

    /* Affichage de toutes les données du morceau */
    @Override
    public String toString() {
        return "Track{" +
                "name='" + name + '\'' +
                ", duration=" + duration +
                ", artist='" + artist + '\'' +
                ", trackID=" + tid +
                '}';
    }
}

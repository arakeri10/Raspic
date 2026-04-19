package fr.arakeri10.raspik.songs;

import java.util.ArrayList;

/**
 * Représente un morceau musical.
 * Contient un identifiant unique, un nom, une durée et éventuellement un artiste.
 */
public class Track {

    /** Compteur statique pour générer les identifiants uniques */
    private static int trackID = 0;

    /** Identifiant unique du morceau */
    private final int tid;

    /** Nom du morceau */
    private final String name;

    /** Durée du morceau en secondes */
    private final int duration;

    /** Nom de l'artiste (peut être null) */
    private final String artist;

    /**
     * Constructeur complet.
     * Crée un morceau avec un nom, une durée et un artiste.
     *
     * @param name nom du morceau
     * @param duration durée en secondes
     * @param artist nom de l'artiste
     */
    public Track(String name, int duration, String artist) {
        this.name = name;
        this.duration = duration;
        this.artist = artist;
        this.tid = trackID++;
    }

    /**
     * Constructeur sans artiste.
     * L'artiste sera considéré comme non renseigné.
     *
     * @param name nom du morceau
     * @param duration durée en secondes
     */
    public Track(String name, int duration) {
        this.name = name;
        this.duration = duration;
        this.artist = null;
        this.tid = trackID++;
    }

    /**
     * Simule la lecture du morceau.
     * (Utilisé uniquement en mode console)
     */
    public void play() {
        System.out.println("Track " + this.name + " (ID: " + tid + ") is playing.");
        try {
            Thread.sleep(duration * 1000L);   // Pause pendant la durée du morceau
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /** @return nom du morceau */
    public String getName() { return name; }

    /** @return durée en secondes */
    public int getDuration() { return duration; }

    /**
     * @return nom de l'artiste ou chaîne vide si non renseigné
     */
    public String getArtist() {
        return artist == null ? "" : artist;
    }

    /** @return identifiant unique du morceau */
    public int getTrackID() { return tid; }

    /**
     * Synchronise le compteur d'identifiants après chargement depuis les fichiers.
     *
     * @param loaded liste des morceaux chargés
     */
    public static void syncCounter(ArrayList<Track> loaded) {
        int max = -1;
        for (Track t : loaded) {
            if (t.tid > max) max = t.tid;
        }
        trackID = max + 1;
    }

    /**
     * Représentation textuelle simple du morceau.
     */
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

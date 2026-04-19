package fr.arakeri10.raspik.ressouces;

import fr.arakeri10.raspik.songs.Track;

import java.util.ArrayList;

/**
 * Gère une liste de morceaux.
 * Permet d'ajouter, retirer, vider et rechercher des tracks.
 */
public class TracksList {

    /** Liste des morceaux */
    private ArrayList<Track> tracks;

    /**
     * Constructeur.
     * Initialise une liste vide de morceaux.
     */
    public TracksList() {
        this.tracks = new ArrayList<>();
    }

    /**
     * Retourne la liste complète des morceaux.
     *
     * @return liste des tracks
     */
    public ArrayList<Track> getTracks() {
        return tracks;
    }

    /**
     * Ajoute un morceau à la liste.
     *
     * @param track morceau à ajouter
     */
    public void addTrack(Track track) {
        this.tracks.add(track);
    }

    /**
     * Retire un morceau de la liste.
     *
     * @param track morceau à retirer
     */
    public void removeTrack(Track track) {
        this.tracks.remove(track);
    }

    /**
     * Vide complètement la liste des morceaux.
     */
    public void clearTracks() {
        this.tracks.clear();
    }

    /**
     * Recherche un morceau par son nom.
     *
     * @param name nom du morceau
     * @return track trouvé ou null si aucun
     */
    public Track getTrack(String name) {
        for (Track track : tracks) {
            if (track.getName().equalsIgnoreCase(name)) {
                return track;
            }
        }
        return null;
    }

    /**
     * Recherche un morceau par son identifiant.
     *
     * @param id identifiant du morceau
     * @return track trouvé ou null si aucun
     */
    public Track getTrack(int id) {
        for (Track track : tracks) {
            if (track.getTrackID() == id) {
                return track;
            }
        }
        return null;
    }
}

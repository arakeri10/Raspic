package fr.arakeri10.raspik.songs;

import java.util.ArrayList;

/**
 * Représente un avis laissé par un utilisateur sur un morceau.
 * Contient une note (1 à 5), un commentaire, l'auteur et le morceau concerné.
 */
public class Review {

    /** Compteur statique pour générer les identifiants uniques */
    private static int reviewID = 0;

    /** Identifiant unique de l'avis */
    private final int id;

    /** Identifiant du morceau concerné */
    private final int trackID;

    /** Identifiant de l'auteur de l'avis */
    private final int authorID;

    /** Pseudo de l'auteur */
    private final String authorPseudo;

    /** Note donnée (entre 1 et 5) */
    private int rating;

    /** Commentaire associé à l'avis */
    private String comment;

    /**
     * Constructeur.
     * Crée un avis avec un morceau, un auteur, une note et un commentaire.
     * La note est automatiquement bornée entre 1 et 5.
     *
     * @param trackID identifiant du morceau
     * @param authorID identifiant de l'auteur
     * @param authorPseudo pseudo de l'auteur
     * @param rating note donnée (1 à 5)
     * @param comment commentaire écrit
     */
    public Review(int trackID, int authorID, String authorPseudo, int rating, String comment) {
        this.trackID = trackID;
        this.authorID = authorID;
        this.authorPseudo = authorPseudo;
        this.comment = comment;
        this.rating = Math.max(1, Math.min(5, rating));
        this.id = reviewID++;
    }

    /** @return identifiant de l'avis */
    public int getId() { return id; }

    /** @return identifiant du morceau concerné */
    public int getTrackID() { return trackID; }

    /** @return identifiant de l'auteur */
    public int getAuthorID() { return authorID; }

    /** @return pseudo de l'auteur */
    public String getAuthorPseudo() { return authorPseudo; }

    /** @return note donnée */
    public int getRating() { return rating; }

    /**
     * Modifie la note.
     * La note reste toujours entre 1 et 5.
     */
    public void setRating(int rating) {
        this.rating = Math.max(1, Math.min(5, rating));
    }

    /** @return commentaire de l'avis */
    public String getComment() { return comment; }

    /** Modifie le commentaire */
    public void setComment(String comment) { this.comment = comment; }

    /**
     * Retourne la note sous forme d'étoiles.
     * Exemple : "***--"
     *
     * @return chaîne représentant la note
     */
    public String getStars() {
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < rating; i++) stars.append("*");
        for (int i = rating; i < 5; i++) stars.append("-");
        return stars.toString();
    }

    /**
     * Synchronise le compteur d'identifiants après chargement depuis les fichiers.
     *
     * @param loaded liste des avis chargés
     */
    public static void syncCounter(ArrayList<Review> loaded) {
        int max = -1;
        for (Review r : loaded) {
            if (r.id > max) max = r.id;
        }
        reviewID = max + 1;
    }

    /**
     * Représentation textuelle simple de l'avis.
     */
    @Override
    public String toString() {
        return "Review{" +
                "id=" + id +
                ", trackID=" + trackID +
                ", authorPseudo='" + authorPseudo + '\'' +
                ", rating=" + getStars() +
                ", comment='" + comment + '\'' +
                '}';
    }
}

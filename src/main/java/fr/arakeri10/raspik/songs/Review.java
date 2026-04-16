package fr.arakeri10.raspik.songs;

import java.util.ArrayList;

public class Review {

    /* Attributs de notre classe Review */
    private static int reviewID = 0;                 /* Compteur du nombre d'identifiants créés */
    private final int id;                            /* Identifiant unique de l'avis */

    private final int trackID;                       /* Identifiant du morceau concerné par l'avis */
    private final int authorID;                      /* Identifiant de l'auteur de l'avis */
    private final String authorPseudo;               /* Pseudo de l'auteur de l'avis */

    private int rating;                              /* Note donnée au morceau (entre 1 et 5) */
    private String comment;                          /* Commentaire écrit par l'utilisateur */

    /* Constructeur : Pour créer un avis, on a besoin du morceau, de l'auteur, d'une note et d'un commentaire */
    public Review(int trackID, int authorID, String authorPseudo, int rating, String comment) {
        this.trackID = trackID;
        this.authorID = authorID;
        this.authorPseudo = authorPseudo;
        this.comment = comment;
        this.rating = Math.max(1, Math.min(5, rating));   /* La note est toujours comprise entre 1 et 5 */
        this.id = reviewID;
        reviewID++;
    }

    /* Récupération des valeurs des attributs de notre avis */
    public int getId() { return id; }
    public int getTrackID() { return trackID; }
    public int getAuthorID() { return authorID; }
    public String getAuthorPseudo() { return authorPseudo; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = Math.max(1, Math.min(5, rating)); }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    /* Retourne la note sous forme d'étoiles (exemple : "***--") */
    public String getStars() {
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < rating; i++) stars.append("*");   /* Ajout des étoiles pleines */
        for (int i = rating; i < 5; i++) stars.append("-");   /* Ajout des tirets pour compléter jusqu'à 5 */
        return stars.toString();
    }

    /* Synchronisation du compteur d'identifiants après le chargement des avis depuis la liste des avis */
    public static void syncCounter(ArrayList<Review> loaded) {
        int max = -1;
        for (Review r : loaded) {                        /* On cherche l'identifiant le plus grand étant dans notre liste d'avis chargés */
            if (r.id > max) max = r.id;
        }
        reviewID = max + 1;                              /* Le prochain avis qui sera créé aura comme identifiant unique
                                                            le plus grand existant dans la liste avant création du nouvel avis + 1. */
    }

    /* Affichage de toutes les données de l'avis */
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


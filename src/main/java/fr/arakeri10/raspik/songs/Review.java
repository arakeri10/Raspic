package fr.arakeri10.raspik.songs;

import java.util.ArrayList;

public class Review {

    private static int reviewID = 0;

    private final int id;
    private final int trackID;
    private final int authorID;
    private final String authorPseudo;
    private int rating;
    private String comment;

    public Review(int trackID, int authorID, String authorPseudo, int rating, String comment) {
        this.trackID = trackID;
        this.authorID = authorID;
        this.authorPseudo = authorPseudo;
        this.comment = comment;
        this.rating = Math.max(1, Math.min(5, rating));
        this.id = reviewID;
        reviewID++;
    }

    public int getId() { return id; }
    public int getTrackID() { return trackID; }
    public int getAuthorID() { return authorID; }
    public String getAuthorPseudo() { return authorPseudo; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = Math.max(1, Math.min(5, rating)); }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getStars() {
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < rating; i++) stars.append("*");
        for (int i = rating; i < 5; i++) stars.append("-");
        return stars.toString();
    }

    public static void syncCounter(ArrayList<Review> loaded) {
        int max = -1;
        for (Review r : loaded) {
            if (r.id > max) max = r.id;
        }
        reviewID = max + 1;
    }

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

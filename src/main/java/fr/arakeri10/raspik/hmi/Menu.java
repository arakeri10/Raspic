package fr.arakeri10.raspik.hmi;

import fr.arakeri10.raspik.artist.Group;
import fr.arakeri10.raspik.artist.Solo;
import fr.arakeri10.raspik.songs.Albums;
import fr.arakeri10.raspik.songs.Playlist;
import fr.arakeri10.raspik.songs.Review;
import fr.arakeri10.raspik.songs.Track;

import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    /* Scanner utilisé pour lire les données entrées par l'utilisateur */
    private static final Scanner scanner = new Scanner(System.in);

    /* Lecture d'une valeur entière */
    public static int getIntValue() {
        try {
            String line = scanner.nextLine().trim();
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /* Lecture d'une chaîne de caractère */
    public static String getStringValue() {
        return scanner.nextLine();
    }

    // ==================== Menus Principaux ====================

    /* Affichage du menu principal */
    public static void showMainMenu() {
        System.out.println("\n========== Welcome to Raspik! ==========\n");
        System.out.println("1. Login");
        System.out.println("2. Create an account");
        System.out.println("3. Simple Visitor");
        System.out.println("4. Exit");
        System.out.print("\nEnter your choice: ");
    }

    /* Affichage du menu principa avec le nom de l'utilisateur */
    public static void showMainMenu(String name) {
        System.out.println("\n========== Welcome back, " + name + "! ==========\n");
        System.out.println("1. Login");
        System.out.println("2. Create an account");
        System.out.println("3. Simple Visitor");
        System.out.println("4. Exit");
        System.out.print("\nEnter your choice: ");
    }

    /* Menu de connexion */
    public static void showLoginMenu() {
        System.out.println("\n--- Login Menu ---");
        System.out.println("1. Admin login");
        System.out.println("2. Subscribed login");
        System.out.println("3. Back to Main Menu");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    /* Menu visiteur */
    public static void showVisitorMenu() {
        System.out.println("\n--- Visitor Menu ---");
        System.out.println("1. Browse & Listen to Music");
        System.out.println("2. Return to main menu");
        System.out.print("Enter your choice: ");
    }

    /* Menu abonné */
    public static void showSubscribedMenu() {
        System.out.println("\n--- Subscribed Menu ---");
        System.out.println("1. Browse & Listen to music");
        System.out.println("2. Create a playlist");
        System.out.println("3. Manage your playlists");
        System.out.println("4. View your history");
        System.out.println("5. Rate & review a track");
        System.out.println("6. View reviews for a track");
        System.out.println("7. Collaborative playlists");
        System.out.println("8. Log out");
        System.out.print("Enter your choice: ");
    }

    // ==================== Menu Admin ====================

    /* Menu administrateur */
    public static void showAdminMenu() {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1. Manage artists (Solo)");
        System.out.println("2. Manage groups");
        System.out.println("3. Manage albums");
        System.out.println("4. Manage tracks");
        System.out.println("5. View statistics");
        System.out.println("6. View all reviews");
        System.out.println("7. Log out");
        System.out.print("Enter your choice: ");
    }

    /* Gestion des artistes solo */
    public static void showManageArtistsMenu() {
        System.out.println("\n--- Manage Solo Artists ---");
        System.out.println("1. List all artists");
        System.out.println("2. Add a new artist");
        System.out.println("3. View artist details");
        System.out.println("4. Back");
        System.out.print("Enter your choice: ");
    }

    /* Gestion des groupes */
    public static void showManageGroupsMenu() {
        System.out.println("\n--- Manage Groups ---");
        System.out.println("1. List all groups");
        System.out.println("2. Add a new group");
        System.out.println("3. Add member to group");
        System.out.println("4. View group details");
        System.out.println("5. Back");
        System.out.print("Enter your choice: ");
    }

    /*Gestion des albums */
    public static void showManageAlbumsMenu() {
        System.out.println("\n--- Manage Albums ---");
        System.out.println("1. List all albums");
        System.out.println("2. Add a new album (solo artist)");
        System.out.println("3. Add a new album (group)");
        System.out.println("4. Add track to album");
        System.out.println("5. View album details");
        System.out.println("6. Back");
        System.out.print("Enter your choice: ");
    }

    /* Gestions des chansons */
    public static void showManageTracksMenu() {
        System.out.println("\n--- Manage Tracks ---");
        System.out.println("1. List all tracks");
        System.out.println("2. Add a new track");
        System.out.println("3. Remove a track");
        System.out.println("4. View track details");
        System.out.println("5. Back");
        System.out.print("Enter your choice: ");
    }

    // ==================== Catalogue ====================

    /* Menu catalogue */
    public static void showCatalogueMenu() {
        System.out.println("\n--- Catalogue ---");
        System.out.println("1. Search & play a track");
        System.out.println("2. Browse albums");
        System.out.println("3. Browse artists (Solo)");
        System.out.println("4. Browse groups");
        System.out.println("5. List all tracks");
        System.out.println("6. Back");
        System.out.print("Enter your choice: ");
    }

    // ==================== Affichage Détails ====================

    /* Affichage des détails d'une chanson */
    public static void showTrackDetails(Track track) {
        System.out.println("\n  === Track Details ===");
        System.out.println("  Name     : " + track.getName());
        System.out.println("  Artist   : " + track.getArtist());
        System.out.println("  Duration : " + formatDuration(track.getDuration()));
        System.out.println("  ID       : " + track.getTrackID());
    }

    /* Actions possibles sur une chanson */
    public static void showTrackActions() {
        System.out.println("\n  1. Play this track");
        System.out.println("  2. View artist info");
        System.out.println("  3. Back");
        System.out.print("  Choice: ");
    }

    /* Affichage des détails d'un album */
    public static void showAlbumDetails(Albums album) {
        System.out.println("\n  === Album Details ===");
        System.out.println("  Name        : " + album.getName());
        System.out.println("  Description : " + album.getDescription());
        String artistName = album.getArtist() != null ? album.getArtist().getName() :
                (album.getGroup() != null ? album.getGroup().getName() + " (group)" : "Unknown");
        System.out.println("  Artist/Group: " + artistName);
        System.out.println("  Tracks (" + album.getTracks().size() + "):");
        for (int i = 0; i < album.getTracks().size(); i++) {
            System.out.println("    " + (i + 1) + ". " + album.getTracks().get(i));
        }
    }

    /* Actions possibles sur un album */
    public static void showAlbumActions() {
        System.out.println("\n  1. Select a track from this album");
        System.out.println("  2. View artist/group info");
        System.out.println("  3. Back");
        System.out.print("  Choice: ");
    }

    /* Affochage des détails d'un artiste solo */
    public static void showSoloDetails(Solo solo) {
        System.out.println("\n  === Artist Details ===");
        System.out.println("  Name        : " + solo.getName());
        System.out.println("  Description : " + solo.getDescription());
        System.out.println("  Albums (" + solo.getAlbums().size() + "):");
        for (int i = 0; i < solo.getAlbums().size(); i++) {
            System.out.println("    " + (i + 1) + ". " + solo.getAlbums().get(i).getName());
        }
        System.out.println("  Singles/Tracks (" + solo.getTracks().size() + "):");
        for (int i = 0; i < solo.getTracks().size(); i++) {
            System.out.println("    " + (i + 1) + ". " + solo.getTracks().get(i).getName());
        }
    }

    /* Actions possibles sur un artiste solo */
    public static void showSoloActions() {
        System.out.println("\n  1. Select an album");
        System.out.println("  2. Select a track");
        System.out.println("  3. Back");
        System.out.print("  Choice: ");
    }

    /* Affichage des détails d'un groupe */
    public static void showGroupDetails(Group group) {
        System.out.println("\n  === Group Details ===");
        System.out.println("  Name        : " + group.getName());
        System.out.println("  Description : " + group.getDescription());
        System.out.println("  Members (" + group.getMembers().size() + "):");
        for (int i = 0; i < group.getMembers().size(); i++) {
            System.out.println("    " + (i + 1) + ". " + group.getMembers().get(i).getName());
        }
    }

    /* Action possibles sur un groupe */
    public static void showGroupActions() {
        System.out.println("\n  1. View a member's details");
        System.out.println("  2. Back");
        System.out.print("  Choice: ");
    }

    /* Affichage des statistiques */
    public static void showStatistics(int nbUsers, int nbTracks, int nbAlbums, int nbSolos, int nbGroups, int nbPlaylists, int nbReviews) {
        System.out.println("\n  === Statistics ===");
        System.out.println("  Users      : " + nbUsers);
        System.out.println("  Tracks     : " + nbTracks);
        System.out.println("  Albums     : " + nbAlbums);
        System.out.println("  Artists    : " + nbSolos);
        System.out.println("  Groups     : " + nbGroups);
        System.out.println("  Playlists  : " + nbPlaylists);
        System.out.println("  Reviews    : " + nbReviews);
    }

    // ==================== Écoute simulée (CLI) ====================

    /* Simulation de la lecture d'une chanson */
    public static void simulatePlay(Track track) {
        int totalSec = Math.min(track.getDuration(), 5); // on simule max 5 sec en CLI
        System.out.println("\n  ♪ Now playing: " + track.getName() + " by " + track.getArtist());
        System.out.print("  [");
        for (int i = 0; i < 20; i++) {
            System.out.print("=");
            System.out.flush();
            try {
                Thread.sleep((totalSec * 1000L) / 20);
            } catch (InterruptedException e) {
                break;
            }
        }
        System.out.println("] Done!");
    }

    // ==================== Menus Notation & Avis ====================

    
    public static void showReviewMenu() {
        System.out.println("\n=== Rate & Review a Track ===");
        System.out.print("Enter the track name (or 'back' to return): ");
    }

    public static void showRatingPrompt() {
        System.out.print("Enter your rating (1-5 stars): ");
    }

    public static void showCommentPrompt() {
        System.out.print("Enter your comment (or press Enter to skip): ");
    }

    public static void showReviewsForTrack(Track track, ArrayList<Review> reviews) {
        System.out.println("\n=== Reviews for: " + track.getName() + " ===");
        if (reviews.isEmpty()) {
            System.out.println("No reviews yet for this track.");
        } else {
            double avgRating = reviews.stream().mapToInt(Review::getRating).average().orElse(0);
            System.out.printf("Average rating: %.1f/5 (%d reviews)%n", avgRating, reviews.size());
            System.out.println("-----------------------------------");
            for (Review review : reviews) {
                System.out.println("[" + review.getStars() + "] by " + review.getAuthorPseudo());
                if (review.getComment() != null && !review.getComment().isBlank()) {
                    System.out.println("   \"" + review.getComment() + "\"");
                }
                System.out.println();
            }
        }
    }

    public static void showViewReviewMenu() {
        System.out.println("\n=== View Reviews ===");
        System.out.print("Enter the track name (or 'back' to return): ");
    }

    // ==================== Menus Playlist ====================

    public static void showCollaborativePlaylistMenu() {
        System.out.println("\n=== Collaborative Playlists ===");
        System.out.println("1. Create a collaborative playlist");
        System.out.println("2. Join a collaborative playlist");
        System.out.println("3. Add a track to collaborative playlist");
        System.out.println("4. Remove a track from collaborative playlist");
        System.out.println("5. View collaborative playlists");
        System.out.println("6. Leave a collaborative playlist");
        System.out.println("7. Return");
        System.out.print("Enter your choice: ");
    }

    public static void showPlaylistDetails(Playlist playlist) {
        System.out.println("\n--- Playlist: " + playlist.getName() + " ---");
        System.out.println("Description: " + playlist.getDescription());
        System.out.println("Collaborative: " + (playlist.isCollaborative() ? "Yes" : "No"));
        System.out.println("Contributors: " + playlist.getAuthor().size());
        System.out.println("Tracks (" + playlist.getTracks().size() + "):");
        if (playlist.getTracks().isEmpty()) {
            System.out.println("  (empty)");
        } else {
            for (int i = 0; i < playlist.getTracks().size(); i++) {
                System.out.println("  " + (i + 1) + ". " + playlist.getTracks().get(i));
            }
        }
    }

    public static void showCollaborativePlaylistList(ArrayList<Playlist> playlists) {
        System.out.println("\n=== Available Collaborative Playlists ===");
        if (playlists.isEmpty()) {
            System.out.println("No collaborative playlists available.");
        } else {
            for (int i = 0; i < playlists.size(); i++) {
                Playlist p = playlists.get(i);
                System.out.println((i + 1) + ". " + p.getName() +
                        " (" + p.getTracks().size() + " tracks, " +
                        p.getAuthor().size() + " contributors)");
            }
        }
    }

    public static void showPlaylistManagementMenu() {
        System.out.println("\n=== Manage Your Playlists ===");
        System.out.println("1. View your playlists");
        System.out.println("2. Add a track to a playlist");
        System.out.println("3. Remove a track from a playlist");
        System.out.println("4. Delete a playlist");
        System.out.println("5. Return");
        System.out.print("Enter your choice: ");
    }

    // ==================== Utilitaires ====================

    public static String formatDuration(int seconds) {
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    public static void clearScreen() {
        // On évite l'appel système en mode non-interactif
        System.out.println("\n");
    }

    public static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void showMessage(String message) {
        System.out.println(message);
    }

    public static void showError(String message) {
        System.out.println("[ERROR] " + message);
    }

    public static void showSuccess(String message) {
        System.out.println("[OK] " + message);
    }

    public static void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}

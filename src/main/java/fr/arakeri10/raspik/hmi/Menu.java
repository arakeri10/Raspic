package fr.arakeri10.raspik.hmi;

import fr.arakeri10.raspik.songs.Playlist;
import fr.arakeri10.raspik.songs.Review;
import fr.arakeri10.raspik.songs.Track;
import fr.arakeri10.raspik.users.Subscribed;
import fr.arakeri10.raspik.users.Visitor;

import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    private static final Scanner scanner = new Scanner(System.in);

    public static int getIntValue() {
        try {
            return scanner.nextInt();
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static String getStringValue() {
        return scanner.nextLine();
    }

    public static void showMainMenu() {
        System.out.println("Welcome to Raspik!\n");
        System.out.println("Menu:");
        System.out.println("1. Login");
        System.out.println("2. Create an account");
        System.out.println("3. Simple Visitor");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void showMainMenu(String name) {
        System.out.println("Welcome to " + name + "!\n");
        System.out.println("Menu:");
        System.out.println("1. Login");
        System.out.println("2. Create an account");
        System.out.println("3. Simple Visitor");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void showLoginMenu() {
        System.out.println("Login Menu:");
        System.out.println("1. Admin login");
        System.out.println("2. Subscribed login");
        System.out.println("3. Back to Main Menu");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void showVisitorMenu() {
        System.out.println("Visitor Menu:");
        System.out.println("1. Show Music Library");
        System.out.println("2. Return to main menu");
        System.out.print("Enter your choice: ");
    }

    public static void showSubscribedMenu() {
        System.out.println("Subscribed Menu:");
        System.out.println("1. Listen to music");
        System.out.println("2. Create a playlist");
        System.out.println("3. Manage your playlists");
        System.out.println("4. View your history");
        System.out.println("5. Rate & review a track");
        System.out.println("6. View reviews for a track");
        System.out.println("7. Collaborative playlists");
        System.out.println("8. Log out");
        System.out.print("Enter your choice: ");
    }

    public static void showAdminMenu() {
        System.out.println("Admin Menu:");
        System.out.println("1. Manage artists");
        System.out.println("2. Manage albums");
        System.out.println("3. Manage tracks");
        System.out.println("4. View statistics");
        System.out.println("5. View all reviews");
        System.out.println("6. Log out");
        System.out.print("Enter your choice: ");
    }

    public static void showCatalogueMenu(Visitor visitor) {
        System.out.println("Catalogue Menu:");
        System.out.println("1. Find a track");
        System.out.println("2. Find an album");
        System.out.println("3. Find an artist");
        System.out.println("4. Find a group");
        System.out.println("5. Return to Visitor Menu");
        System.out.print("Enter your choice: ");
    }

    public static void showCatalogueMenu(Subscribed subscribed) {
        System.out.println("Catalogue Menu:");
        System.out.println("1. Find a track");
        System.out.println("2. Find an album");
        System.out.println("3. Find an artist");
        System.out.println("4. Find a group");
        System.out.println("5. Return to Subscriber Menu");
        System.out.print("Enter your choice: ");
    }

    // ==================== Menus Notation & Avis ====================

    public static void showReviewMenu() {
        System.out.println("\n=== Rate & Review a Track ===");
        System.out.println("Enter the track name (or 'back' to return): ");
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
        System.out.println("Enter the track name (or 'back' to return): ");
    }

    // ==================== Menus Playlist Collaborative ====================

    public static void showCollaborativePlaylistMenu() {
        System.out.println("\n=== Collaborative Playlists ===");
        System.out.println("1. Create a collaborative playlist");
        System.out.println("2. Join a collaborative playlist");
        System.out.println("3. Add a track to collaborative playlist");
        System.out.println("4. Remove a track from collaborative playlist");
        System.out.println("5. View collaborative playlists");
        System.out.println("6. Leave a collaborative playlist");
        System.out.println("7. Return to Subscriber Menu");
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
        System.out.println();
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
        System.out.println();
    }

    // ==================== Menu Gestion Playlists ====================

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

    public static void clearScreen() {
        if (System.getProperty("os.name").contains("Windows")) executeCommand("cls");
        else executeCommand("clear");
    }

    public static void executeCommand(String command) {
        try {
            Process p;
            if (System.getProperty("os.name").toLowerCase().startsWith("win"))
                p = new ProcessBuilder("cmd.exe", "/c", command).inheritIO().start();
            else
                p = new ProcessBuilder("bash", "-c", command).inheritIO().start();
            p.waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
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
}

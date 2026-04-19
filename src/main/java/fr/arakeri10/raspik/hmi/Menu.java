package fr.arakeri10.raspik.hmi;

import fr.arakeri10.raspik.artist.Group;
import fr.arakeri10.raspik.artist.Solo;
import fr.arakeri10.raspik.songs.Albums;
import fr.arakeri10.raspik.songs.Playlist;
import fr.arakeri10.raspik.songs.Review;
import fr.arakeri10.raspik.songs.Track;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Gère l'affichage de tous les menus du programme en mode console.
 * Contient aussi des méthodes utilitaires pour lire les entrées utilisateur
 * et afficher les détails des éléments (tracks, albums, artistes, etc.).
 */
public class Menu {

    /** Scanner utilisé pour lire les entrées utilisateur */
    private static final Scanner scanner = new Scanner(System.in);

    // ==================== Lecture des valeurs ====================

    /**
     * Lit une valeur entière entrée par l'utilisateur.
     * Retourne -1 si la valeur n'est pas un entier valide.
     *
     * @return entier saisi ou -1 si erreur
     */
    public static int getIntValue() {
        try {
            String line = scanner.nextLine().trim();
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Lit une chaîne de caractères entrée par l'utilisateur.
     *
     * @return chaîne saisie
     */
    public static String getStringValue() {
        return scanner.nextLine();
    }

    // ==================== Menus Principaux ====================

    /**
     * Affiche le menu principal.
     */
    public static void showMainMenu() {
        System.out.println("\n========== Welcome to Raspik! ==========\n");
        System.out.println("1. Login");
        System.out.println("2. Create an account");
        System.out.println("3. Simple Visitor");
        System.out.println("4. Exit");
        System.out.print("\nEnter your choice: ");
    }

    /**
     * Affiche le menu principal avec le nom de l'utilisateur connecté.
     *
     * @param name nom de l'utilisateur
     */
    public static void showMainMenu(String name) {
        System.out.println("\n========== Welcome back, " + name + "! ==========\n");
        System.out.println("1. Login");
        System.out.println("2. Create an account");
        System.out.println("3. Simple Visitor");
        System.out.println("4. Exit");
        System.out.print("\nEnter your choice: ");
    }

    /**
     * Affiche le menu de connexion.
     */
    public static void showLoginMenu() {
        System.out.println("\n--- Login Menu ---");
        System.out.println("1. Admin login");
        System.out.println("2. Subscribed login");
        System.out.println("3. Back to Main Menu");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    /**
     * Affiche le menu visiteur.
     */
    public static void showVisitorMenu() {
        System.out.println("\n--- Visitor Menu ---");
        System.out.println("1. Browse & Listen to Music");
        System.out.println("2. Return to main menu");
        System.out.print("Enter your choice: ");
    }

    /**
     * Affiche le menu abonné.
     */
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

    /**
     * Affiche le menu administrateur.
     */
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

    // ==================== Catalogue ====================

    /**
     * Affiche le menu du catalogue musical.
     */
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

    /**
     * Affiche les détails d'une chanson.
     *
     * @param track chanson à afficher
     */
    public static void showTrackDetails(Track track) {
        System.out.println("\n  === Track Details ===");
        System.out.println("  Name     : " + track.getName());
        System.out.println("  Artist   : " + track.getArtist());
        System.out.println("  Duration : " + formatDuration(track.getDuration()));
        System.out.println("  ID       : " + track.getTrackID());
    }

    /**
     * Affiche les détails d'un album.
     *
     * @param album album à afficher
     */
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

    /**
     * Affiche les détails d'un artiste solo.
     *
     * @param solo artiste solo
     */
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

    /**
     * Affiche les détails d'un groupe.
     *
     * @param group groupe à afficher
     */
    public static void showGroupDetails(Group group) {
        System.out.println("\n  === Group Details ===");
        System.out.println("  Name        : " + group.getName());
        System.out.println("  Description : " + group.getDescription());
        System.out.println("  Members (" + group.getMembers().size() + "):");
        for (int i = 0; i < group.getMembers().size(); i++) {
            System.out.println("    " + (i + 1) + ". " + group.getMembers().get(i).getName());
        }
    }

    // ==================== Reviews ====================

    /**
     * Affiche le menu pour noter et commenter une chanson.
     */
    public static void showReviewMenu() {
        System.out.println("\n=== Rate & Review a Track ===");
        System.out.print("Enter the track name (or 'back' to return): ");
    }

    /**
     * Affiche les avis d'une chanson.
     *
     * @param track   chanson concernée
     * @param reviews liste des avis
     */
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

    // ==================== Playlists ====================

    /**
     * Affiche les détails d'une playlist.
     *
     * @param playlist playlist à afficher
     */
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

    // ==================== Utilitaires ====================

   /**
     * Formate une durée en secondes
     *
     * @param seconds durée en secondes
     * @return durée formatée
     */
    public static String formatDuration(int seconds) {
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    /**
     * Efface l'affichage de la console.
     * Utilise un saut de ligne pour simuler un nettoyage
     */
    public static void clearScreen() {
        System.out.println("\n");
    }

    /**
     * Met le programme en pause pendant un certain temps.
     * Utilise Thread.sleep().
     *
     * @param ms durée de la pause
     */
    public static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();   // rétablit l'état d'interruption
        }
    }


    public static void showMessage(String message) {
        System.out.println(message);
    }

    public static void showError(String message) {
        System.out.println("[ERROR] " + message);
    }

    /**
     * Affiche un message de succès.
     *
     * @param message texte à afficher
     */
    public static void showSuccess(String message) {
        System.out.println("[OK] " + message);
    }

    /**
     * Attend que l'utilisateur appuie sur Entrée pour continuer.
     * Utilisé pour marquer une pause entre deux écrans dans l'interface console.
     */
    public static void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}

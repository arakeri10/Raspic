package fr.arakeri10.raspik.software;

import fr.arakeri10.raspik.hmi.Menu;
import fr.arakeri10.raspik.ressouces.Choice;
import fr.arakeri10.raspik.songs.Playlist;
import fr.arakeri10.raspik.songs.Review;
import fr.arakeri10.raspik.songs.Track;
import fr.arakeri10.raspik.users.Administrator;
import fr.arakeri10.raspik.users.Subscribed;
import fr.arakeri10.raspik.users.User;
import fr.arakeri10.raspik.users.Visitor;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class MenuManager {

    private Choice choice;
    private User currentUser;
    private Visitor visitors;

    public MenuManager() {
        this.choice = Choice.MAIN_MENU;
    }

    public void subscribedlogin(ArrayList<User> users) {
        System.out.println("Login Menu:");
        System.out.print("Enter your email: ");
        String email;
        do {
            email = Menu.getStringValue();
            if (email.isBlank() || !User.isValidEmail(email))
                System.out.println("Invalid email format. Please enter a valid email: ");
        } while (email.isBlank() || !User.isValidEmail(email));

        System.out.print("Enter your password: ");
        String password;
        do {
            password = Menu.getStringValue();
        } while (password.isBlank());

        currentUser = Subscribed.login(users, email, password);
        if (currentUser == null) {
            Menu.showError("Login failed. Returning to main menu.");
            Menu.pause(2000);
            choice = Choice.MAIN_MENU;
        } else {
            choice = Choice.SUBSCRIBED_MENU;
        }
    }

    public void administratorlogin(ArrayList<User> users) {
        System.out.println("Admin Login Menu:");
        System.out.print("Enter your email: ");
        String email;
        do {
            email = Menu.getStringValue();
            if (email.isBlank() || !User.isValidEmail(email))
                System.out.println("Invalid email format. Please enter a valid email: ");
        } while (email.isBlank() || !User.isValidEmail(email));

        System.out.print("Enter your password: ");
        String password;
        do {
            password = Menu.getStringValue();
        } while (password.isBlank());

        currentUser = Administrator.login(users, email, password);
        if (currentUser == null) {
            Menu.showError("Login failed. Returning to main menu.");
            Menu.pause(2000);
            choice = Choice.MAIN_MENU;
        } else {
            visitors = null;
            choice = Choice.ADMIN_MENU;
        }
    }

    public void createAccount() {
        System.out.println("Create Account Menu:");
        System.out.print("Enter your first name: ");
        String firstName;
        do {
            firstName = Menu.getStringValue();
        } while (firstName.isBlank());

        System.out.print("Enter your last name: ");
        String lastName;
        do {
            lastName = Menu.getStringValue();
        } while (lastName.isBlank());

        System.out.print("Enter your email: ");
        String email;
        do {
            email = Menu.getStringValue();
            if (email.isBlank() || !User.isValidEmail(email))
                System.out.println("Invalid email format. Please enter a valid email: ");
        } while (email.isBlank() || !User.isValidEmail(email));

        System.out.print("Enter your pseudo: ");
        String pseudo;
        do {
            pseudo = Menu.getStringValue();
        } while (pseudo.isBlank());

        System.out.print("Enter your password: ");
        String password;
        do {
            password = Menu.getStringValue();
        } while (password.isBlank());

        currentUser = new Subscribed(firstName, lastName, email, pseudo, password);
    }

    public void newVisistor() {
        System.out.println("Welcome Visitor! You can listen to music but you won't be able to create playlists or view subscription details. Enjoy!");
        Menu.pause(2000);
        visitors = new Visitor();
        currentUser = null;
    }

    public void catalogueMenu(Software software) {
        if (visitors != null) Menu.showCatalogueMenu(visitors);
        else if (currentUser != null) Menu.showCatalogueMenu((Subscribed) currentUser);

        switch (Menu.getIntValue()) {
            case 1:
                System.out.println("Find a track by ? :");
                System.out.println("1. Track name");
                System.out.println("2. Track ID");
                switch (Menu.getIntValue()) {
                    case 1:
                        Menu.clearScreen();
                        System.out.println("Enter the track name: ");
                        Track track = software.getTrack(Menu.getStringValue());
                        if (track != null) System.out.println(track);
                        else Menu.showError("Track not found.");
                        Menu.pause(2000);
                        break;
                    case 2:
                        Menu.clearScreen();
                        System.out.println("Enter the track ID: ");
                        track = software.getTrack(Menu.getIntValue());
                        if (track != null) System.out.println(track);
                        else Menu.showError("Track not found.");
                        Menu.pause(2000);
                        break;
                    default:
                        choice = Choice.CATALOGUE_MENU;
                }
                break;
            case 2:
                // TODO find albums
                break;
            case 3:
                // TODO find artist
                break;
            case 4:
                // TODO find group
                break;
            case 5:
                if (visitors != null) choice = Choice.VISITOR_MENU;
                else choice = Choice.SUBSCRIBED_MENU;
                break;
            default:
                if (visitors != null) choice = Choice.VISITOR_MENU;
                else choice = Choice.SUBSCRIBED_MENU;
        }
    }

    public void VisitorMenu() {
        if (Menu.getIntValue() == 1) choice = Choice.CATALOGUE_MENU;
        else choice = Choice.MAIN_MENU;
    }

    public void SubscriptionMenu(Software software) {
        Menu.showSubscribedMenu();
        switch (Menu.getIntValue()) {
            case 1:
                choice = Choice.CATALOGUE_MENU;
                break;
            case 2:
                createPlaylist(software);
                break;
            case 3:
                managePlaylist(software);
                break;
            case 4:
                showHistory();
                break;
            case 5:
                reviewTrackMenu(software);
                break;
            case 6:
                viewReviewsMenu(software);
                break;
            case 7:
                choice = Choice.COLLABORATIVE_PLAYLIST_MENU;
                break;
            case 8:
                currentUser = null;
                choice = Choice.MAIN_MENU;
                break;
            default:
                choice = Choice.SUBSCRIBED_MENU;
        }
    }

    public void mainMenu() {
        if (currentUser != null) Menu.showMainMenu(currentUser.getFirstName());
        else Menu.showMainMenu();
        switch (Menu.getIntValue()) {
            case 1 -> {
                Menu.clearScreen();
                Menu.showLoginMenu();
                choice = switch (Menu.getIntValue()) {
                    case 1 -> Choice.ADMIN_LOGIN;
                    case 2 -> Choice.SUBSCRIBED_LOGIN;
                    case 4 -> Choice.EXIT;
                    default -> Choice.MAIN_MENU;
                };
            }
            case 2 -> choice = Choice.NEW_SUBSCRIPTION_MENU;
            case 3 -> choice = Choice.VISITOR_LOGIN;
            case 4 -> choice = Choice.EXIT;
            default -> System.out.println("Invalid choice. Please try again.");
        }
    }

    // ==================== Gestion des Playlists ====================

    public void createPlaylist(Software software) {
        Subscribed subscribed = (Subscribed) currentUser;
        System.out.println("Create Playlist Menu:");
        System.out.print("Enter your playlist name: ");
        String playlistName;
        do {
            playlistName = Menu.getStringValue();
        } while (playlistName.isBlank());

        System.out.print("Enter the description: ");
        String description;
        do {
            description = Menu.getStringValue();
        } while (description.isBlank());

        System.out.print("Make it collaborative? (yes/no): ");
        String collab = Menu.getStringValue();
        boolean isCollaborative = collab.equalsIgnoreCase("yes") || collab.equalsIgnoreCase("y");

        Playlist playlist = new Playlist(playlistName, description, subscribed.getUserID(), isCollaborative);
        subscribed.addPlaylist(playlist);
        software.getPlaylists().add(playlist);

        Menu.showSuccess("Playlist '" + playlistName + "' created!" +
                (isCollaborative ? " (collaborative)" : ""));
        Menu.pause(2000);
    }

    public void managePlaylist(Software software) {
        Subscribed subscribed = (Subscribed) currentUser;
        Menu.showPlaylistManagementMenu();
        switch (Menu.getIntValue()) {
            case 1:
                if (subscribed.getPlaylists().isEmpty()) {
                    Menu.showMessage("You have no playlists.");
                } else {
                    for (Playlist p : subscribed.getPlaylists()) {
                        Menu.showPlaylistDetails(p);
                    }
                }
                Menu.pause(3000);
                break;
            case 2:
                addTrackToPlaylist(subscribed, software);
                break;
            case 3:
                removeTrackFromPlaylist(subscribed);
                break;
            case 4:
                deletePlaylist(subscribed, software);
                break;
            default:
                break;
        }
    }

    private void addTrackToPlaylist(Subscribed subscribed, Software software) {
        if (subscribed.getPlaylists().isEmpty()) {
            Menu.showError("You have no playlists. Create one first.");
            Menu.pause(2000);
            return;
        }
        System.out.println("Your playlists:");
        for (int i = 0; i < subscribed.getPlaylists().size(); i++) {
            System.out.println((i + 1) + ". " + subscribed.getPlaylists().get(i).getName());
        }
        System.out.print("Select a playlist: ");
        int pIndex = Menu.getIntValue() - 1;
        if (pIndex < 0 || pIndex >= subscribed.getPlaylists().size()) {
            Menu.showError("Invalid selection.");
            return;
        }
        Playlist playlist = subscribed.getPlaylists().get(pIndex);

        System.out.print("Enter the track name to add: ");
        String trackName = Menu.getStringValue();
        Track track = software.getTrack(trackName);
        if (track == null) {
            Menu.showError("Track not found.");
        } else {
            playlist.addTrack(track.getName(), subscribed.getUserID());
            Menu.showSuccess("Track '" + track.getName() + "' added to playlist '" + playlist.getName() + "'.");
        }
        Menu.pause(2000);
    }

    private void removeTrackFromPlaylist(Subscribed subscribed) {
        if (subscribed.getPlaylists().isEmpty()) {
            Menu.showError("You have no playlists.");
            Menu.pause(2000);
            return;
        }
        System.out.println("Your playlists:");
        for (int i = 0; i < subscribed.getPlaylists().size(); i++) {
            System.out.println((i + 1) + ". " + subscribed.getPlaylists().get(i).getName());
        }
        System.out.print("Select a playlist: ");
        int pIndex = Menu.getIntValue() - 1;
        if (pIndex < 0 || pIndex >= subscribed.getPlaylists().size()) {
            Menu.showError("Invalid selection.");
            return;
        }
        Playlist playlist = subscribed.getPlaylists().get(pIndex);

        if (playlist.getTracks().isEmpty()) {
            Menu.showError("Playlist is empty.");
            Menu.pause(2000);
            return;
        }
        for (int i = 0; i < playlist.getTracks().size(); i++) {
            System.out.println((i + 1) + ". " + playlist.getTracks().get(i));
        }
        System.out.print("Select a track to remove: ");
        int tIndex = Menu.getIntValue() - 1;
        if (tIndex < 0 || tIndex >= playlist.getTracks().size()) {
            Menu.showError("Invalid selection.");
        } else {
            String removed = playlist.getTracks().remove(tIndex);
            Menu.showSuccess("Track '" + removed + "' removed from playlist.");
        }
        Menu.pause(2000);
    }

    private void deletePlaylist(Subscribed subscribed, Software software) {
        if (subscribed.getPlaylists().isEmpty()) {
            Menu.showError("You have no playlists.");
            Menu.pause(2000);
            return;
        }
        System.out.println("Your playlists:");
        for (int i = 0; i < subscribed.getPlaylists().size(); i++) {
            System.out.println((i + 1) + ". " + subscribed.getPlaylists().get(i).getName());
        }
        System.out.print("Select a playlist to delete: ");
        int pIndex = Menu.getIntValue() - 1;
        if (pIndex < 0 || pIndex >= subscribed.getPlaylists().size()) {
            Menu.showError("Invalid selection.");
        } else {
            Playlist removed = subscribed.getPlaylists().remove(pIndex);
            software.getPlaylists().remove(removed);
            Menu.showSuccess("Playlist '" + removed.getName() + "' deleted.");
        }
        Menu.pause(2000);
    }

    // ==================== Système de Notation & Avis ====================

    public void reviewTrackMenu(Software software) {
        Menu.showReviewMenu();
        String trackName = Menu.getStringValue();
        if (trackName.equalsIgnoreCase("back")) return;

        Track track = software.getTrack(trackName);
        if (track == null) {
            Menu.showError("Track '" + trackName + "' not found.");
            Menu.pause(2000);
            return;
        }

        // Vérifier si l'utilisateur a déjà laissé un avis
        Subscribed subscribed = (Subscribed) currentUser;
        boolean alreadyReviewed = software.getReviews().stream()
                .anyMatch(r -> r.getTrackID() == track.getTrackID() && r.getAuthorID() == subscribed.getUserID());

        if (alreadyReviewed) {
            Menu.showError("You have already reviewed this track. You can only leave one review per track.");
            Menu.pause(2000);
            return;
        }

        Menu.showRatingPrompt();
        int rating = Menu.getIntValue();
        if (rating < 1 || rating > 5) {
            Menu.showError("Invalid rating. Must be between 1 and 5.");
            Menu.pause(2000);
            return;
        }

        Menu.getStringValue(); // consume newline
        Menu.showCommentPrompt();
        String comment = Menu.getStringValue();

        Review review = new Review(track.getTrackID(), subscribed.getUserID(), subscribed.getPseudo(), rating, comment);
        software.getReviews().add(review);

        Menu.showSuccess("Review submitted! " + review.getStars());
        Menu.pause(2000);
    }

    public void viewReviewsMenu(Software software) {
        Menu.showViewReviewMenu();
        String trackName = Menu.getStringValue();
        if (trackName.equalsIgnoreCase("back")) return;

        Track track = software.getTrack(trackName);
        if (track == null) {
            Menu.showError("Track '" + trackName + "' not found.");
            Menu.pause(2000);
            return;
        }

        ArrayList<Review> trackReviews = software.getReviews().stream()
                .filter(r -> r.getTrackID() == track.getTrackID())
                .collect(Collectors.toCollection(ArrayList::new));

        Menu.showReviewsForTrack(track, trackReviews);
        Menu.pause(5000);
    }

    public void viewAllReviews(Software software) {
        System.out.println("\n=== All Reviews ===");
        if (software.getReviews().isEmpty()) {
            System.out.println("No reviews yet.");
        } else {
            for (Review review : software.getReviews()) {
                Track track = software.getTrack(review.getTrackID());
                String trackName = (track != null) ? track.getName() : "Unknown Track";
                System.out.println("[" + review.getStars() + "] " + trackName + " - by " + review.getAuthorPseudo() +
                        (review.getComment().isBlank() ? "" : " : \"" + review.getComment() + "\""));
            }
        }
        Menu.pause(5000);
    }

    // ==================== Playlist Collaborative ====================

    public void collaborativePlaylistMenu(Software software) {
        Menu.showCollaborativePlaylistMenu();
        Subscribed subscribed = (Subscribed) currentUser;

        switch (Menu.getIntValue()) {
            case 1:
                createCollaborativePlaylist(subscribed, software);
                break;
            case 2:
                joinCollaborativePlaylist(subscribed, software);
                break;
            case 3:
                addTrackToCollaborativePlaylist(subscribed, software);
                break;
            case 4:
                removeTrackFromCollaborativePlaylist(subscribed, software);
                break;
            case 5:
                viewCollaborativePlaylists(software);
                break;
            case 6:
                leaveCollaborativePlaylist(subscribed, software);
                break;
            case 7:
                choice = Choice.SUBSCRIBED_MENU;
                break;
            default:
                choice = Choice.COLLABORATIVE_PLAYLIST_MENU;
        }
    }

    private void createCollaborativePlaylist(Subscribed subscribed, Software software) {
        System.out.print("Enter playlist name: ");
        String name = Menu.getStringValue();
        if (name.isBlank()) {
            Menu.showError("Name cannot be empty.");
            return;
        }
        System.out.print("Enter description: ");
        String desc = Menu.getStringValue();

        Playlist playlist = new Playlist(name, desc.isBlank() ? "Collaborative playlist" : desc,
                subscribed.getUserID(), true);
        subscribed.addPlaylist(playlist);
        software.getPlaylists().add(playlist);
        Menu.showSuccess("Collaborative playlist '" + name + "' created!");
        Menu.pause(2000);
    }

    private void joinCollaborativePlaylist(Subscribed subscribed, Software software) {
        ArrayList<Playlist> collabPlaylists = software.getPlaylists().stream()
                .filter(p -> p.isCollaborative() && !p.isAuthor(subscribed.getUserID()))
                .collect(Collectors.toCollection(ArrayList::new));

        if (collabPlaylists.isEmpty()) {
            Menu.showMessage("No collaborative playlists available to join.");
            Menu.pause(2000);
            return;
        }

        Menu.showCollaborativePlaylistList(collabPlaylists);
        System.out.print("Select a playlist to join (number): ");
        int index = Menu.getIntValue() - 1;
        if (index < 0 || index >= collabPlaylists.size()) {
            Menu.showError("Invalid selection.");
            return;
        }

        Playlist selected = collabPlaylists.get(index);
        selected.addAuthor(subscribed.getUserID());
        subscribed.addPlaylist(selected);
        Menu.showSuccess("You joined the playlist '" + selected.getName() + "'!");
        Menu.pause(2000);
    }

    private void addTrackToCollaborativePlaylist(Subscribed subscribed, Software software) {
        ArrayList<Playlist> myCollabPlaylists = subscribed.getPlaylists().stream()
                .filter(Playlist::isCollaborative)
                .collect(Collectors.toCollection(ArrayList::new));

        if (myCollabPlaylists.isEmpty()) {
            Menu.showError("You are not part of any collaborative playlist.");
            Menu.pause(2000);
            return;
        }

        System.out.println("Your collaborative playlists:");
        for (int i = 0; i < myCollabPlaylists.size(); i++) {
            System.out.println((i + 1) + ". " + myCollabPlaylists.get(i).getName());
        }
        System.out.print("Select a playlist: ");
        int pIndex = Menu.getIntValue() - 1;
        if (pIndex < 0 || pIndex >= myCollabPlaylists.size()) {
            Menu.showError("Invalid selection.");
            return;
        }

        System.out.print("Enter the track name to add: ");
        String trackName = Menu.getStringValue();
        Track track = software.getTrack(trackName);
        if (track == null) {
            Menu.showError("Track not found.");
        } else {
            myCollabPlaylists.get(pIndex).addTrack(track.getName(), subscribed.getUserID());
            Menu.showSuccess("Track '" + track.getName() + "' added!");
        }
        Menu.pause(2000);
    }

    private void removeTrackFromCollaborativePlaylist(Subscribed subscribed, Software software) {
        ArrayList<Playlist> myCollabPlaylists = subscribed.getPlaylists().stream()
                .filter(Playlist::isCollaborative)
                .collect(Collectors.toCollection(ArrayList::new));

        if (myCollabPlaylists.isEmpty()) {
            Menu.showError("You are not part of any collaborative playlist.");
            Menu.pause(2000);
            return;
        }

        System.out.println("Your collaborative playlists:");
        for (int i = 0; i < myCollabPlaylists.size(); i++) {
            System.out.println((i + 1) + ". " + myCollabPlaylists.get(i).getName());
        }
        System.out.print("Select a playlist: ");
        int pIndex = Menu.getIntValue() - 1;
        if (pIndex < 0 || pIndex >= myCollabPlaylists.size()) {
            Menu.showError("Invalid selection.");
            return;
        }

        Playlist playlist = myCollabPlaylists.get(pIndex);
        if (playlist.getTracks().isEmpty()) {
            Menu.showError("Playlist is empty.");
            Menu.pause(2000);
            return;
        }

        for (int i = 0; i < playlist.getTracks().size(); i++) {
            System.out.println((i + 1) + ". " + playlist.getTracks().get(i));
        }
        System.out.print("Select a track to remove: ");
        int tIndex = Menu.getIntValue() - 1;
        if (tIndex >= 0 && tIndex < playlist.getTracks().size()) {
            String removed = playlist.getTracks().remove(tIndex);
            Menu.showSuccess("Track '" + removed + "' removed.");
        } else {
            Menu.showError("Invalid selection.");
        }
        Menu.pause(2000);
    }

    private void viewCollaborativePlaylists(Software software) {
        ArrayList<Playlist> collabPlaylists = software.getPlaylists().stream()
                .filter(Playlist::isCollaborative)
                .collect(Collectors.toCollection(ArrayList::new));

        if (collabPlaylists.isEmpty()) {
            Menu.showMessage("No collaborative playlists exist yet.");
        } else {
            for (Playlist p : collabPlaylists) {
                Menu.showPlaylistDetails(p);
            }
        }
        Menu.pause(5000);
    }

    private void leaveCollaborativePlaylist(Subscribed subscribed, Software software) {
        ArrayList<Playlist> myCollabPlaylists = subscribed.getPlaylists().stream()
                .filter(Playlist::isCollaborative)
                .collect(Collectors.toCollection(ArrayList::new));

        if (myCollabPlaylists.isEmpty()) {
            Menu.showError("You are not part of any collaborative playlist.");
            Menu.pause(2000);
            return;
        }

        System.out.println("Your collaborative playlists:");
        for (int i = 0; i < myCollabPlaylists.size(); i++) {
            System.out.println((i + 1) + ". " + myCollabPlaylists.get(i).getName());
        }
        System.out.print("Select a playlist to leave: ");
        int pIndex = Menu.getIntValue() - 1;
        if (pIndex < 0 || pIndex >= myCollabPlaylists.size()) {
            Menu.showError("Invalid selection.");
            return;
        }

        Playlist playlist = myCollabPlaylists.get(pIndex);
        playlist.removeAuthor(subscribed.getUserID());
        subscribed.getPlaylists().remove(playlist);
        Menu.showSuccess("You left the playlist '" + playlist.getName() + "'.");
        Menu.pause(2000);
    }

    // ==================== Historique ====================

    private void showHistory() {
        Subscribed subscribed = (Subscribed) currentUser;
        System.out.println("\n=== Your Listening History ===");
        if (subscribed.getHistory().isEmpty()) {
            System.out.println("No history yet. Start listening to some music!");
        } else {
            for (int i = 0; i < subscribed.getHistory().size(); i++) {
                System.out.println((i + 1) + ". " + subscribed.getHistory().get(i).getName());
            }
        }
        Menu.pause(3000);
    }

    public void editPlaylist() {
        Subscribed subscribed = (Subscribed) currentUser;
        System.out.println("Edit Playlist Menu:");
    }

    // ==================== Getters/Setters ====================

    public Choice getChoice() {
        return choice;
    }

    public void setChoice(Choice choice) {
        this.choice = choice;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public Visitor getVisitors() {
        return visitors;
    }

    public void setVisitors(Visitor visitors) {
        this.visitors = visitors;
    }
}

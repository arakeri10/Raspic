package fr.arakeri10.raspik.software;

import fr.arakeri10.raspik.artist.Group;
import fr.arakeri10.raspik.artist.Solo;
import fr.arakeri10.raspik.hmi.Menu;
import fr.arakeri10.raspik.ressouces.Choice;
import fr.arakeri10.raspik.songs.Albums;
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
    private Visitor visitor;

    public MenuManager() {
        this.choice = Choice.MAIN_MENU;
    }

    // ==================== Menus principaux ====================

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

    public void subscribedlogin(ArrayList<User> users) {
        System.out.println("\n--- Subscriber Login ---");
        System.out.print("Enter your email: ");
        String email = Menu.getStringValue();
        if (email.isBlank() || !User.isValidEmail(email)) {
            Menu.showError("Invalid email format.");
            Menu.pause(1500);
            choice = Choice.MAIN_MENU;
            return;
        }
        System.out.print("Enter your password: ");
        String password = Menu.getStringValue();
        if (password.isBlank()) {
            Menu.showError("Password cannot be empty.");
            Menu.pause(1500);
            choice = Choice.MAIN_MENU;
            return;
        }
        currentUser = Subscribed.login(users, email, password);
        if (currentUser == null) {
            Menu.showError("Login failed. Returning to main menu.");
            Menu.pause(1500);
            choice = Choice.MAIN_MENU;
        } else {
            visitor = null;
            choice = Choice.SUBSCRIBED_MENU;
        }
    }

    public void administratorlogin(ArrayList<User> users) {
        System.out.println("\n--- Admin Login ---");
        System.out.print("Enter your email: ");
        String email = Menu.getStringValue();
        if (email.isBlank() || !User.isValidEmail(email)) {
            Menu.showError("Invalid email format.");
            Menu.pause(1500);
            choice = Choice.MAIN_MENU;
            return;
        }
        System.out.print("Enter your password: ");
        String password = Menu.getStringValue();
        if (password.isBlank()) {
            Menu.showError("Password cannot be empty.");
            Menu.pause(1500);
            choice = Choice.MAIN_MENU;
            return;
        }
        currentUser = Administrator.login(users, email, password);
        if (currentUser == null) {
            Menu.showError("Login failed. Returning to main menu.");
            Menu.pause(1500);
            choice = Choice.MAIN_MENU;
        } else {
            visitor = null;
            choice = Choice.ADMIN_MENU;
        }
    }

    public void createAccount() {
        System.out.println("\n--- Create Account ---");
        System.out.print("First name: ");
        String firstName = Menu.getStringValue();
        System.out.print("Last name: ");
        String lastName = Menu.getStringValue();
        System.out.print("Email: ");
        String email = Menu.getStringValue();
        if (!User.isValidEmail(email)) {
            Menu.showError("Invalid email.");
            Menu.pause(1500);
            return;
        }
        System.out.print("Pseudo: ");
        String pseudo = Menu.getStringValue();
        System.out.print("Password: ");
        String password = Menu.getStringValue();
        if (firstName.isBlank() || lastName.isBlank() || pseudo.isBlank() || password.isBlank()) {
            Menu.showError("All fields are required.");
            Menu.pause(1500);
            return;
        }
        currentUser = new Subscribed(firstName, lastName, email, pseudo, password);
    }

    public void newVisitor() {
        System.out.println("Welcome Visitor! You have 5 free listens. Enjoy!");
        Menu.pause(1500);
        visitor = new Visitor();
        currentUser = null;
    }

    // ==================== Menu Abonné ====================

    public void subscriptionMenu(Software software) {
        Menu.showSubscribedMenu();
        switch (Menu.getIntValue()) {
            case 1 -> choice = Choice.CATALOGUE_MENU;
            case 2 -> createPlaylist(software);
            case 3 -> managePlaylist(software);
            case 4 -> showHistory();
            case 5 -> reviewTrackMenu(software);
            case 6 -> viewReviewsMenu(software);
            case 7 -> choice = Choice.COLLABORATIVE_PLAYLIST_MENU;
            case 8 -> { currentUser = null; choice = Choice.MAIN_MENU; }
            default -> choice = Choice.SUBSCRIBED_MENU;
        }
    }

    // ==================== Menu Visiteur ====================

    public void visitorMenu() {
        Menu.showVisitorMenu();
        switch (Menu.getIntValue()) {
            case 1 -> choice = Choice.CATALOGUE_MENU;
            default -> { visitor = null; choice = Choice.MAIN_MENU; }
        }
    }

    // ==================== Catalogue (unifié visitor/subscribed) ====================

    public void catalogueMenu(Software software) {
        System.out.println();
        if (visitor != null) {
            System.out.println("  [Visitor mode - " + visitor.getListenRemaining() + " listens remaining]");
        }
        Menu.showCatalogueMenu();

        switch (Menu.getIntValue()) {
            case 1 -> searchAndPlayTrack(software);
            case 2 -> browseAlbums(software);
            case 3 -> browseArtists(software);
            case 4 -> browseGroups(software);
            case 5 -> listAllTracks(software);
            case 6 -> returnFromCatalogue();
            default -> {} // reste dans CATALOGUE_MENU
        }
    }

    private void returnFromCatalogue() {
        if (visitor != null) choice = Choice.VISITOR_MENU;
        else if (currentUser != null) choice = Choice.SUBSCRIBED_MENU;
        else choice = Choice.MAIN_MENU;
    }

    // ==================== Recherche & Écoute ====================

    private void searchAndPlayTrack(Software software) {
        System.out.print("Enter track name: ");
        String name = Menu.getStringValue();
        Track track = software.getTrack(name);
        if (track == null) {
            Menu.showError("Track '" + name + "' not found.");
            Menu.pressEnterToContinue();
            return;
        }
        showTrackInteraction(track, software);
    }

    private void showTrackInteraction(Track track, Software software) {
        Menu.showTrackDetails(track);

        // Afficher la note moyenne
        ArrayList<Review> trackReviews = software.getReviews().stream()
                .filter(r -> r.getTrackID() == track.getTrackID())
                .collect(Collectors.toCollection(ArrayList::new));
        if (!trackReviews.isEmpty()) {
            double avg = trackReviews.stream().mapToInt(Review::getRating).average().orElse(0);
            System.out.printf("  Rating   : %.1f/5 (%d reviews)%n", avg, trackReviews.size());
        }

        Menu.showTrackActions();
        switch (Menu.getIntValue()) {
            case 1 -> playTrack(track, software);
            case 2 -> {
                // Trouver l'artiste
                Solo solo = software.getSolo(track.getArtist());
                if (solo != null) {
                    showSoloInteraction(solo, software);
                } else {
                    // Chercher dans les groupes
                    Group group = findGroupForTrack(track, software);
                    if (group != null) showGroupInteraction(group, software);
                    else {
                        Menu.showError("Artist information not found.");
                        Menu.pressEnterToContinue();
                    }
                }
            }
            default -> {}
        }
    }

    private void playTrack(Track track, Software software) {
        if (visitor != null) {
            if (visitor.getListenRemaining() <= 0) {
                Menu.showError("No listens remaining! Create an account for unlimited listening.");
                Menu.pressEnterToContinue();
                return;
            }
            visitor.decreaseListenRemaining();
            System.out.println("  [" + visitor.getListenRemaining() + " listens remaining]");
        }
        if (currentUser instanceof Subscribed) {
            ((Subscribed) currentUser).getHistory().add(track);
        }
        Menu.simulatePlay(track);
        Menu.pressEnterToContinue();
    }

    // ==================== Navigation Albums ====================

    private void browseAlbums(Software software) {
        ArrayList<Albums> allAlbums = software.getAlbums();
        if (allAlbums.isEmpty()) {
            Menu.showMessage("No albums in the library.");
            Menu.pressEnterToContinue();
            return;
        }
        System.out.println("\n--- All Albums ---");
        for (int i = 0; i < allAlbums.size(); i++) {
            Albums a = allAlbums.get(i);
            String by = a.getArtist() != null ? a.getArtist().getName() :
                    (a.getGroup() != null ? a.getGroup().getName() : "?");
            System.out.println("  " + (i + 1) + ". " + a.getName() + " — by " + by);
        }
        System.out.print("Select an album (0 to go back): ");
        int idx = Menu.getIntValue() - 1;
        if (idx < 0 || idx >= allAlbums.size()) return;
        showAlbumInteraction(allAlbums.get(idx), software);
    }

    private void showAlbumInteraction(Albums album, Software software) {
        Menu.showAlbumDetails(album);
        Menu.showAlbumActions();
        switch (Menu.getIntValue()) {
            case 1 -> {
                System.out.print("  Track number: ");
                int tIdx = Menu.getIntValue() - 1;
                if (tIdx >= 0 && tIdx < album.getTracks().size()) {
                    Track t = software.getTrack(album.getTracks().get(tIdx));
                    if (t != null) showTrackInteraction(t, software);
                    else Menu.showError("Track not found in library.");
                }
            }
            case 2 -> {
                if (album.getArtist() != null) showSoloInteraction(album.getArtist(), software);
                else if (album.getGroup() != null) showGroupInteraction(album.getGroup(), software);
            }
            default -> {}
        }
    }

    // ==================== Navigation Artistes Solo ====================

    private void browseArtists(Software software) {
        ArrayList<Solo> allSolos = software.getSolos();
        if (allSolos.isEmpty()) {
            Menu.showMessage("No artists in the library.");
            Menu.pressEnterToContinue();
            return;
        }
        System.out.println("\n--- All Artists (Solo) ---");
        for (int i = 0; i < allSolos.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + allSolos.get(i).getName());
        }
        System.out.print("Select an artist (0 to go back): ");
        int idx = Menu.getIntValue() - 1;
        if (idx < 0 || idx >= allSolos.size()) return;
        showSoloInteraction(allSolos.get(idx), software);
    }

    private void showSoloInteraction(Solo solo, Software software) {
        // Recalculer albums et tracks liés
        ArrayList<Albums> soloAlbums = software.getAlbums().stream()
                .filter(a -> a.getArtist() != null && a.getArtist().getName().equalsIgnoreCase(solo.getName()))
                .collect(Collectors.toCollection(ArrayList::new));
        ArrayList<Track> soloTracks = software.getTracks().stream()
                .filter(t -> t.getArtist().equalsIgnoreCase(solo.getName()))
                .collect(Collectors.toCollection(ArrayList::new));

        System.out.println("\n  === Artist: " + solo.getName() + " ===");
        System.out.println("  Description : " + solo.getDescription());
        System.out.println("  Albums (" + soloAlbums.size() + "):");
        for (int i = 0; i < soloAlbums.size(); i++)
            System.out.println("    " + (i + 1) + ". " + soloAlbums.get(i).getName());
        System.out.println("  Tracks (" + soloTracks.size() + "):");
        for (int i = 0; i < soloTracks.size(); i++)
            System.out.println("    " + (i + 1) + ". " + soloTracks.get(i).getName() + " (" + Menu.formatDuration(soloTracks.get(i).getDuration()) + ")");

        Menu.showSoloActions();
        switch (Menu.getIntValue()) {
            case 1 -> {
                System.out.print("  Album number: ");
                int idx = Menu.getIntValue() - 1;
                if (idx >= 0 && idx < soloAlbums.size())
                    showAlbumInteraction(soloAlbums.get(idx), software);
            }
            case 2 -> {
                System.out.print("  Track number: ");
                int idx = Menu.getIntValue() - 1;
                if (idx >= 0 && idx < soloTracks.size())
                    showTrackInteraction(soloTracks.get(idx), software);
            }
            default -> {}
        }
    }

    // ==================== Navigation Groupes ====================

    private void browseGroups(Software software) {
        ArrayList<Group> allGroups = software.getGroups();
        if (allGroups.isEmpty()) {
            Menu.showMessage("No groups in the library.");
            Menu.pressEnterToContinue();
            return;
        }
        System.out.println("\n--- All Groups ---");
        for (int i = 0; i < allGroups.size(); i++) {
            Group g = allGroups.get(i);
            System.out.println("  " + (i + 1) + ". " + g.getName() + " (" + g.getMembers().size() + " members)");
        }
        System.out.print("Select a group (0 to go back): ");
        int idx = Menu.getIntValue() - 1;
        if (idx < 0 || idx >= allGroups.size()) return;
        showGroupInteraction(allGroups.get(idx), software);
    }

    private void showGroupInteraction(Group group, Software software) {
        Menu.showGroupDetails(group);

        // Albums du groupe
        ArrayList<Albums> groupAlbums = software.getAlbums().stream()
                .filter(a -> a.getGroup() != null && a.getGroup().getName().equalsIgnoreCase(group.getName()))
                .collect(Collectors.toCollection(ArrayList::new));
        if (!groupAlbums.isEmpty()) {
            System.out.println("  Albums (" + groupAlbums.size() + "):");
            for (int i = 0; i < groupAlbums.size(); i++)
                System.out.println("    " + (i + 1) + ". " + groupAlbums.get(i).getName());
        }

        System.out.println("\n  1. View a member's details");
        System.out.println("  2. Select an album");
        System.out.println("  3. Back");
        System.out.print("  Choice: ");
        switch (Menu.getIntValue()) {
            case 1 -> {
                System.out.print("  Member number: ");
                int idx = Menu.getIntValue() - 1;
                if (idx >= 0 && idx < group.getMembers().size())
                    showSoloInteraction(group.getMembers().get(idx), software);
            }
            case 2 -> {
                System.out.print("  Album number: ");
                int idx = Menu.getIntValue() - 1;
                if (idx >= 0 && idx < groupAlbums.size())
                    showAlbumInteraction(groupAlbums.get(idx), software);
            }
            default -> {}
        }
    }

    private void listAllTracks(Software software) {
        if (software.getTracks().isEmpty()) {
            Menu.showMessage("No tracks in the library.");
            Menu.pressEnterToContinue();
            return;
        }
        System.out.println("\n--- All Tracks ---");
        for (int i = 0; i < software.getTracks().size(); i++) {
            Track t = software.getTracks().get(i);
            System.out.println("  " + (i + 1) + ". " + t.getName() + " — " + t.getArtist() + " (" + Menu.formatDuration(t.getDuration()) + ")");
        }
        System.out.print("Select a track to view details (0 to go back): ");
        int idx = Menu.getIntValue() - 1;
        if (idx >= 0 && idx < software.getTracks().size())
            showTrackInteraction(software.getTracks().get(idx), software);
    }

    private Group findGroupForTrack(Track track, Software software) {
        for (Albums album : software.getAlbums()) {
            if (album.getTracks().contains(track.getName()) && album.getGroup() != null)
                return album.getGroup();
        }
        return null;
    }

    // ==================== Menu Admin complet ====================

    public void adminMenu(Software software) {
        Menu.showAdminMenu();
        switch (Menu.getIntValue()) {
            case 1 -> manageArtists(software);
            case 2 -> manageGroups(software);
            case 3 -> manageAlbums(software);
            case 4 -> manageTracks(software);
            case 5 -> {
                Menu.showStatistics(
                        software.getUsers().size(),
                        software.getTracks().size(),
                        software.getAlbums().size(),
                        software.getSolos().size(),
                        software.getGroups().size(),
                        software.getPlaylists().size(),
                        software.getReviews().size());
                Menu.pressEnterToContinue();
            }
            case 6 -> viewAllReviews(software);
            case 7 -> { currentUser = null; choice = Choice.MAIN_MENU; }
            default -> {}
        }
    }

    // --- Gestion Artistes Solo ---

    private void manageArtists(Software software) {
        Menu.showManageArtistsMenu();
        switch (Menu.getIntValue()) {
            case 1 -> {
                System.out.println("\n--- All Solo Artists ---");
                if (software.getSolos().isEmpty()) System.out.println("  (none)");
                for (Solo s : software.getSolos())
                    System.out.println("  - " + s.getName() + ": " + s.getDescription());
                Menu.pressEnterToContinue();
            }
            case 2 -> {
                System.out.print("Artist name: ");
                String name = Menu.getStringValue();
                System.out.print("Description: ");
                String desc = Menu.getStringValue();
                if (!name.isBlank()) {
                    software.getSolos().add(new Solo(name, desc.isBlank() ? "No description" : desc));
                    Menu.showSuccess("Artist '" + name + "' added.");
                } else Menu.showError("Name cannot be empty.");
                Menu.pressEnterToContinue();
            }
            case 3 -> {
                System.out.print("Artist name: ");
                String name = Menu.getStringValue();
                Solo solo = software.getSolo(name);
                if (solo != null) showSoloInteraction(solo, software);
                else { Menu.showError("Artist not found."); Menu.pressEnterToContinue(); }
            }
            default -> {}
        }
    }

    // --- Gestion Groupes ---

    private void manageGroups(Software software) {
        Menu.showManageGroupsMenu();
        switch (Menu.getIntValue()) {
            case 1 -> {
                System.out.println("\n--- All Groups ---");
                if (software.getGroups().isEmpty()) System.out.println("  (none)");
                for (Group g : software.getGroups()) {
                    System.out.print("  - " + g.getName() + " | Members: ");
                    System.out.println(g.getMembers().stream().map(Solo::getName).collect(Collectors.joining(", ")));
                }
                Menu.pressEnterToContinue();
            }
            case 2 -> {
                System.out.print("Group name: ");
                String name = Menu.getStringValue();
                System.out.print("Description: ");
                String desc = Menu.getStringValue();
                if (!name.isBlank()) {
                    software.getGroups().add(new Group(name, desc.isBlank() ? "No description" : desc));
                    Menu.showSuccess("Group '" + name + "' added.");
                } else Menu.showError("Name cannot be empty.");
                Menu.pressEnterToContinue();
            }
            case 3 -> {
                System.out.print("Group name: ");
                String gName = Menu.getStringValue();
                Group group = software.getGroup(gName);
                if (group == null) { Menu.showError("Group not found."); Menu.pressEnterToContinue(); return; }
                System.out.print("Artist name to add: ");
                String aName = Menu.getStringValue();
                Solo solo = software.getSolo(aName);
                if (solo == null) { Menu.showError("Artist not found."); Menu.pressEnterToContinue(); return; }
                group.addMember(solo);
                Menu.showSuccess("'" + aName + "' added to group '" + gName + "'.");
                Menu.pressEnterToContinue();
            }
            case 4 -> {
                System.out.print("Group name: ");
                String name = Menu.getStringValue();
                Group group = software.getGroup(name);
                if (group != null) showGroupInteraction(group, software);
                else { Menu.showError("Group not found."); Menu.pressEnterToContinue(); }
            }
            default -> {}
        }
    }

    // --- Gestion Albums ---

    private void manageAlbums(Software software) {
        Menu.showManageAlbumsMenu();
        switch (Menu.getIntValue()) {
            case 1 -> {
                System.out.println("\n--- All Albums ---");
                if (software.getAlbums().isEmpty()) System.out.println("  (none)");
                for (Albums a : software.getAlbums()) System.out.println("  - " + a);
                Menu.pressEnterToContinue();
            }
            case 2 -> { // album par artiste solo
                System.out.print("Album name: ");
                String name = Menu.getStringValue();
                System.out.print("Description: ");
                String desc = Menu.getStringValue();
                System.out.print("Artist name: ");
                String artist = Menu.getStringValue();
                Solo solo = software.getSolo(artist);
                if (solo == null) { Menu.showError("Artist not found."); }
                else if (name.isBlank()) { Menu.showError("Name cannot be empty."); }
                else {
                    Albums album = new Albums(name, desc, solo);
                    software.getAlbums().add(album);
                    solo.getAlbums().add(album);
                    Menu.showSuccess("Album '" + name + "' created.");
                }
                Menu.pressEnterToContinue();
            }
            case 3 -> { // album par groupe
                System.out.print("Album name: ");
                String name = Menu.getStringValue();
                System.out.print("Description: ");
                String desc = Menu.getStringValue();
                System.out.print("Group name: ");
                String groupName = Menu.getStringValue();
                Group group = software.getGroup(groupName);
                if (group == null) { Menu.showError("Group not found."); }
                else if (name.isBlank()) { Menu.showError("Name cannot be empty."); }
                else {
                    Albums album = new Albums(name, desc, group);
                    software.getAlbums().add(album);
                    Menu.showSuccess("Album '" + name + "' created for group '" + groupName + "'.");
                }
                Menu.pressEnterToContinue();
            }
            case 4 -> { // ajouter track à album
                System.out.print("Album name: ");
                String aName = Menu.getStringValue();
                Albums album = software.getAlbum(aName);
                if (album == null) { Menu.showError("Album not found."); Menu.pressEnterToContinue(); return; }
                System.out.print("Track name: ");
                String tName = Menu.getStringValue();
                Track track = software.getTrack(tName);
                if (track == null) { Menu.showError("Track not found."); Menu.pressEnterToContinue(); return; }
                album.addTrack(track.getName());
                Menu.showSuccess("Track '" + tName + "' added to album '" + aName + "'.");
                Menu.pressEnterToContinue();
            }
            case 5 -> {
                System.out.print("Album name: ");
                String name = Menu.getStringValue();
                Albums album = software.getAlbum(name);
                if (album != null) showAlbumInteraction(album, software);
                else { Menu.showError("Album not found."); Menu.pressEnterToContinue(); }
            }
            default -> {}
        }
    }

    // --- Gestion Tracks ---

    private void manageTracks(Software software) {
        Menu.showManageTracksMenu();
        switch (Menu.getIntValue()) {
            case 1 -> {
                System.out.println("\n--- All Tracks ---");
                if (software.getTracks().isEmpty()) System.out.println("  (none)");
                for (Track t : software.getTracks())
                    System.out.println("  [" + t.getTrackID() + "] " + t.getName() + " — " + t.getArtist() + " (" + Menu.formatDuration(t.getDuration()) + ")");
                Menu.pressEnterToContinue();
            }
            case 2 -> {
                System.out.print("Track name: ");
                String name = Menu.getStringValue();
                System.out.print("Duration (seconds): ");
                int dur = Menu.getIntValue();
                System.out.print("Artist name: ");
                String artist = Menu.getStringValue();
                if (name.isBlank() || dur <= 0) { Menu.showError("Invalid track info."); }
                else {
                    Track track = new Track(name, dur, artist.isBlank() ? "Unknown" : artist);
                    software.getTracks().add(track);
                    Menu.showSuccess("Track '" + name + "' added (ID: " + track.getTrackID() + ").");
                }
                Menu.pressEnterToContinue();
            }
            case 3 -> {
                System.out.print("Track name to remove: ");
                String name = Menu.getStringValue();
                Track track = software.getTrack(name);
                if (track != null) {
                    software.getTracks().remove(track);
                    Menu.showSuccess("Track '" + name + "' removed.");
                } else Menu.showError("Track not found.");
                Menu.pressEnterToContinue();
            }
            case 4 -> {
                System.out.print("Track name: ");
                String name = Menu.getStringValue();
                Track track = software.getTrack(name);
                if (track != null) showTrackInteraction(track, software);
                else { Menu.showError("Track not found."); Menu.pressEnterToContinue(); }
            }
            default -> {}
        }
    }

    // ==================== Gestion des Playlists ====================

    public void createPlaylist(Software software) {
        Subscribed subscribed = (Subscribed) currentUser;
        System.out.println("\n--- Create Playlist ---");
        System.out.print("Playlist name: ");
        String playlistName = Menu.getStringValue();
        if (playlistName.isBlank()) { Menu.showError("Name cannot be empty."); return; }
        System.out.print("Description: ");
        String description = Menu.getStringValue();
        System.out.print("Make it collaborative? (yes/no): ");
        String collab = Menu.getStringValue();
        boolean isCollaborative = collab.equalsIgnoreCase("yes") || collab.equalsIgnoreCase("y");

        Playlist playlist = new Playlist(playlistName,
                description.isBlank() ? "No description" : description,
                subscribed.getUserID(), isCollaborative);
        subscribed.addPlaylist(playlist);
        software.getPlaylists().add(playlist);
        Menu.showSuccess("Playlist '" + playlistName + "' created!" + (isCollaborative ? " (collaborative)" : ""));
        Menu.pressEnterToContinue();
    }

    public void managePlaylist(Software software) {
        Subscribed subscribed = (Subscribed) currentUser;
        Menu.showPlaylistManagementMenu();
        switch (Menu.getIntValue()) {
            case 1 -> {
                if (subscribed.getPlaylists().isEmpty()) Menu.showMessage("You have no playlists.");
                else for (Playlist p : subscribed.getPlaylists()) Menu.showPlaylistDetails(p);
                Menu.pressEnterToContinue();
            }
            case 2 -> addTrackToPlaylist(subscribed, software);
            case 3 -> removeTrackFromPlaylist(subscribed);
            case 4 -> deletePlaylist(subscribed, software);
            default -> {}
        }
    }

    private void addTrackToPlaylist(Subscribed sub, Software software) {
        if (sub.getPlaylists().isEmpty()) { Menu.showError("No playlists."); Menu.pressEnterToContinue(); return; }
        for (int i = 0; i < sub.getPlaylists().size(); i++)
            System.out.println((i + 1) + ". " + sub.getPlaylists().get(i).getName());
        System.out.print("Select playlist: ");
        int pIdx = Menu.getIntValue() - 1;
        if (pIdx < 0 || pIdx >= sub.getPlaylists().size()) return;
        System.out.print("Track name: ");
        String name = Menu.getStringValue();
        Track track = software.getTrack(name);
        if (track == null) Menu.showError("Track not found.");
        else {
            sub.getPlaylists().get(pIdx).addTrack(track.getName(), sub.getUserID());
            Menu.showSuccess("Added.");
        }
        Menu.pressEnterToContinue();
    }

    private void removeTrackFromPlaylist(Subscribed sub) {
        if (sub.getPlaylists().isEmpty()) { Menu.showError("No playlists."); Menu.pressEnterToContinue(); return; }
        for (int i = 0; i < sub.getPlaylists().size(); i++)
            System.out.println((i + 1) + ". " + sub.getPlaylists().get(i).getName());
        System.out.print("Select playlist: ");
        int pIdx = Menu.getIntValue() - 1;
        if (pIdx < 0 || pIdx >= sub.getPlaylists().size()) return;
        Playlist pl = sub.getPlaylists().get(pIdx);
        if (pl.getTracks().isEmpty()) { Menu.showError("Empty."); Menu.pressEnterToContinue(); return; }
        for (int i = 0; i < pl.getTracks().size(); i++)
            System.out.println((i + 1) + ". " + pl.getTracks().get(i));
        System.out.print("Track to remove: ");
        int tIdx = Menu.getIntValue() - 1;
        if (tIdx >= 0 && tIdx < pl.getTracks().size()) {
            Menu.showSuccess("Removed '" + pl.getTracks().remove(tIdx) + "'.");
        }
        Menu.pressEnterToContinue();
    }

    private void deletePlaylist(Subscribed sub, Software software) {
        if (sub.getPlaylists().isEmpty()) { Menu.showError("No playlists."); Menu.pressEnterToContinue(); return; }
        for (int i = 0; i < sub.getPlaylists().size(); i++)
            System.out.println((i + 1) + ". " + sub.getPlaylists().get(i).getName());
        System.out.print("Select playlist to delete: ");
        int pIdx = Menu.getIntValue() - 1;
        if (pIdx >= 0 && pIdx < sub.getPlaylists().size()) {
            Playlist removed = sub.getPlaylists().remove(pIdx);
            software.getPlaylists().remove(removed);
            Menu.showSuccess("Deleted '" + removed.getName() + "'.");
        }
        Menu.pressEnterToContinue();
    }

    // ==================== Notation & Avis ====================

    public void reviewTrackMenu(Software software) {
        Menu.showReviewMenu();
        String trackName = Menu.getStringValue();
        if (trackName.equalsIgnoreCase("back")) return;
        Track track = software.getTrack(trackName);
        if (track == null) { Menu.showError("Track not found."); Menu.pressEnterToContinue(); return; }

        Subscribed sub = (Subscribed) currentUser;
        boolean already = software.getReviews().stream()
                .anyMatch(r -> r.getTrackID() == track.getTrackID() && r.getAuthorID() == sub.getUserID());
        if (already) { Menu.showError("You already reviewed this track."); Menu.pressEnterToContinue(); return; }

        Menu.showRatingPrompt();
        int rating = Menu.getIntValue();
        if (rating < 1 || rating > 5) { Menu.showError("Rating must be 1-5."); Menu.pressEnterToContinue(); return; }
        Menu.showCommentPrompt();
        String comment = Menu.getStringValue();

        Review review = new Review(track.getTrackID(), sub.getUserID(), sub.getPseudo(), rating, comment);
        software.getReviews().add(review);
        Menu.showSuccess("Review submitted! " + review.getStars());
        Menu.pressEnterToContinue();
    }

    public void viewReviewsMenu(Software software) {
        Menu.showViewReviewMenu();
        String trackName = Menu.getStringValue();
        if (trackName.equalsIgnoreCase("back")) return;
        Track track = software.getTrack(trackName);
        if (track == null) { Menu.showError("Track not found."); Menu.pressEnterToContinue(); return; }
        ArrayList<Review> reviews = software.getReviews().stream()
                .filter(r -> r.getTrackID() == track.getTrackID())
                .collect(Collectors.toCollection(ArrayList::new));
        Menu.showReviewsForTrack(track, reviews);
        Menu.pressEnterToContinue();
    }

    public void viewAllReviews(Software software) {
        System.out.println("\n=== All Reviews ===");
        if (software.getReviews().isEmpty()) System.out.println("No reviews yet.");
        else for (Review r : software.getReviews()) {
            Track t = software.getTrack(r.getTrackID());
            System.out.println("[" + r.getStars() + "] " + (t != null ? t.getName() : "?") +
                    " — by " + r.getAuthorPseudo() +
                    (r.getComment().isBlank() ? "" : " : \"" + r.getComment() + "\""));
        }
        Menu.pressEnterToContinue();
    }

    // ==================== Playlist Collaborative ====================

    public void collaborativePlaylistMenu(Software software) {
        Menu.showCollaborativePlaylistMenu();
        Subscribed sub = (Subscribed) currentUser;
        switch (Menu.getIntValue()) {
            case 1 -> {
                System.out.print("Name: "); String n = Menu.getStringValue();
                if (n.isBlank()) { Menu.showError("Empty name."); return; }
                System.out.print("Description: "); String d = Menu.getStringValue();
                Playlist p = new Playlist(n, d.isBlank() ? "Collab" : d, sub.getUserID(), true);
                sub.addPlaylist(p); software.getPlaylists().add(p);
                Menu.showSuccess("Created."); Menu.pressEnterToContinue();
            }
            case 2 -> {
                ArrayList<Playlist> avail = software.getPlaylists().stream()
                        .filter(p -> p.isCollaborative() && !p.isAuthor(sub.getUserID()))
                        .collect(Collectors.toCollection(ArrayList::new));
                if (avail.isEmpty()) { Menu.showMessage("None available."); Menu.pressEnterToContinue(); return; }
                Menu.showCollaborativePlaylistList(avail);
                System.out.print("Select: "); int i = Menu.getIntValue() - 1;
                if (i >= 0 && i < avail.size()) {
                    avail.get(i).addAuthor(sub.getUserID()); sub.addPlaylist(avail.get(i));
                    Menu.showSuccess("Joined!"); }
                Menu.pressEnterToContinue();
            }
            case 3 -> {
                ArrayList<Playlist> my = sub.getPlaylists().stream().filter(Playlist::isCollaborative).collect(Collectors.toCollection(ArrayList::new));
                if (my.isEmpty()) { Menu.showError("None."); Menu.pressEnterToContinue(); return; }
                for (int i = 0; i < my.size(); i++) System.out.println((i+1) + ". " + my.get(i).getName());
                System.out.print("Select: "); int pi = Menu.getIntValue() - 1;
                if (pi < 0 || pi >= my.size()) return;
                System.out.print("Track name: "); String tn = Menu.getStringValue();
                Track t = software.getTrack(tn);
                if (t == null) Menu.showError("Not found."); else { my.get(pi).addTrack(t.getName(), sub.getUserID()); Menu.showSuccess("Added."); }
                Menu.pressEnterToContinue();
            }
            case 4 -> {
                ArrayList<Playlist> my = sub.getPlaylists().stream().filter(Playlist::isCollaborative).collect(Collectors.toCollection(ArrayList::new));
                if (my.isEmpty()) { Menu.showError("None."); Menu.pressEnterToContinue(); return; }
                for (int i = 0; i < my.size(); i++) System.out.println((i+1) + ". " + my.get(i).getName());
                System.out.print("Select: "); int pi = Menu.getIntValue() - 1;
                if (pi < 0 || pi >= my.size()) return;
                Playlist pl = my.get(pi);
                if (pl.getTracks().isEmpty()) { Menu.showError("Empty."); Menu.pressEnterToContinue(); return; }
                for (int i = 0; i < pl.getTracks().size(); i++) System.out.println((i+1) + ". " + pl.getTracks().get(i));
                System.out.print("Track to remove: "); int ti = Menu.getIntValue() - 1;
                if (ti >= 0 && ti < pl.getTracks().size()) Menu.showSuccess("Removed '" + pl.getTracks().remove(ti) + "'.");
                Menu.pressEnterToContinue();
            }
            case 5 -> {
                ArrayList<Playlist> all = software.getPlaylists().stream().filter(Playlist::isCollaborative).collect(Collectors.toCollection(ArrayList::new));
                if (all.isEmpty()) Menu.showMessage("None."); else for (Playlist p : all) Menu.showPlaylistDetails(p);
                Menu.pressEnterToContinue();
            }
            case 6 -> {
                ArrayList<Playlist> my = sub.getPlaylists().stream().filter(Playlist::isCollaborative).collect(Collectors.toCollection(ArrayList::new));
                if (my.isEmpty()) { Menu.showError("None."); Menu.pressEnterToContinue(); return; }
                for (int i = 0; i < my.size(); i++) System.out.println((i+1) + ". " + my.get(i).getName());
                System.out.print("Select: "); int pi = Menu.getIntValue() - 1;
                if (pi >= 0 && pi < my.size()) {
                    my.get(pi).removeAuthor(sub.getUserID()); sub.getPlaylists().remove(my.get(pi));
                    Menu.showSuccess("Left."); }
                Menu.pressEnterToContinue();
            }
            case 7 -> choice = Choice.SUBSCRIBED_MENU;
            default -> {}
        }
    }

    // ==================== Historique ====================

    private void showHistory() {
        Subscribed sub = (Subscribed) currentUser;
        System.out.println("\n=== Your Listening History ===");
        if (sub.getHistory().isEmpty()) System.out.println("No history yet.");
        else for (int i = 0; i < sub.getHistory().size(); i++)
            System.out.println("  " + (i + 1) + ". " + sub.getHistory().get(i).getName() + " — " + sub.getHistory().get(i).getArtist());
        Menu.pressEnterToContinue();
    }

    // ==================== Getters/Setters ====================

    public Choice getChoice() { return choice; }
    public void setChoice(Choice choice) { this.choice = choice; }
    public User getCurrentUser() { return currentUser; }
    public void setCurrentUser(User currentUser) { this.currentUser = currentUser; }
    public Visitor getVisitor() { return visitor; }
    public void setVisitor(Visitor visitor) { this.visitor = visitor; }
}

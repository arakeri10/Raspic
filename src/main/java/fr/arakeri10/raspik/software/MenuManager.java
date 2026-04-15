package fr.arakeri10.raspik.software;

import fr.arakeri10.raspik.hmi.Menu;
import fr.arakeri10.raspik.ressouces.Choice;
import fr.arakeri10.raspik.songs.Playlist;
import fr.arakeri10.raspik.songs.Track;
import fr.arakeri10.raspik.users.Administrator;
import fr.arakeri10.raspik.users.Subscribed;
import fr.arakeri10.raspik.users.User;
import fr.arakeri10.raspik.users.Visitor;

import java.util.ArrayList;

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
        choice = Choice.SUBSCRIBED_MENU;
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
        visitors = null;
        choice = Choice.ADMIN_MENU;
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
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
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
                        break;
                    case 2:
                        Menu.clearScreen();
                        System.out.println("Enter the track ID: ");
                        track = software.getTrack(Menu.getIntValue());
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
            default:
                choice = Choice.SUBSCRIBED_MENU;

        }

    }

    public void VisitorMenu() {
        if (Menu.getIntValue() == 1) choice = Choice.CATALOGUE_MENU;
        else choice = Choice.MAIN_MENU;
    }

    public void SubscriptionMenu() {
        Menu.showSubscribedMenu();
        switch (Menu.getIntValue()) {
            case 1:
                Menu.showCatalogueMenu((Subscribed) currentUser);
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            default:
                choice = Choice.MAIN_MENU;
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

    public void createPlaylist() {
        Subscribed subscribed = (Subscribed) currentUser;
        System.out.println("Create Playlist Menu:");
        System.out.print("Enter your playlist name: ");
        String playlistName;
        do {
            playlistName = Menu.getStringValue();
        } while (playlistName.isBlank());

        String description;
        do {
            description = Menu.getStringValue();
        } while (description.isBlank());

        subscribed.addPlaylist(new Playlist(playlistName, description, subscribed.getUserID()));
    }

    public void editPlaylist() {
        Subscribed subscribed = (Subscribed) currentUser;
        System.out.println("Edit Playlist Menu:");


    }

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

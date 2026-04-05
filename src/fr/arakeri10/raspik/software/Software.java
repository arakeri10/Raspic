package fr.arakeri10.raspik.software;

import fr.arakeri10.raspik.Artist.Group;
import fr.arakeri10.raspik.Artist.Solo;
import fr.arakeri10.raspik.Ressouces.Choice;
import fr.arakeri10.raspik.Songs.Albums;
import fr.arakeri10.raspik.Songs.Playlist;
import fr.arakeri10.raspik.Users.Administrator;
import fr.arakeri10.raspik.Users.Subscribed;
import fr.arakeri10.raspik.Users.User;
import fr.arakeri10.raspik.Users.Visitor;

import java.util.ArrayList;
import java.util.logging.Logger;

public class Software {

    private ArrayList<User> users;
    private User currentUser;
    private ArrayList<Albums> albums;
    private ArrayList<Playlist> playlists;
    private ArrayList<Group> groups;
    private ArrayList<Solo> solos;
    private Visitor visitors;

    public Software() {
        this.users = new ArrayList<>();
        this.albums = new ArrayList<>();
        this.playlists = new ArrayList<>();
        this.groups = new ArrayList<>();
        this.solos = new ArrayList<>();
        this.users.add(new Administrator("toto@tata.com", "toto"));
    }

    public void run()  {
        Menu.clearScreen();
        Choice choice = Choice.MAIN_MENU;
        while (choice != Choice.EXIT) {
            switch (choice) {
                case MAIN_MENU:
                    if (currentUser != null) Menu.showMainMenu(currentUser.getFirstName());
                    else Menu.showMainMenu();
                    switch (Menu.getIntValue()) {
                        case 1:
                            Menu.clearScreen();
                            Menu.showLoginMenu();
                            choice = switch (Menu.getIntValue()) {
                                case 1 -> Choice.ADMIN_LOGIN;
                                case 2 -> Choice.SUBSCRIBED_LOGIN;
                                case 4 -> Choice.EXIT;
                                default -> Choice.MAIN_MENU;
                            };
                            break;
                        case 2:
                            choice = Choice.NEW_SUBSCRIPTION_MENU;
                            break;
                        case 3:
                            choice = Choice.VISITOR_LOGIN;
                            break;
                        case 4:
                            choice = Choice.EXIT;
                            break;
                        default:
                            System.out.println("Invalid choice. Please try again.");
                    }
                    Menu.clearScreen();
                    break;
                case ADMIN_LOGIN:
                    currentUser = administratorlogin();
                    choice = Choice.ADMIN_MENU;
                    Menu.clearScreen();
                    break;
                case SUBSCRIBED_LOGIN:
                    currentUser = subscribedlogin();
                    choice = Choice.SUBSCRIBED_MENU;
                    Menu.clearScreen();
                    break;
                case VISITOR_LOGIN:
                    visitors = newVisistor();
                    choice = Choice.VISITOR_MENU;
                    Menu.clearScreen();
                    break;
                case NEW_SUBSCRIPTION_MENU:
                    createAccount();
                    Menu.clearScreen();
                    choice = Choice.MAIN_MENU;
                    break;
                case EXIT:
                    Menu.clearScreen();
                    System.exit(0);
                default:
                    choice = Choice.MAIN_MENU;
                    Menu.clearScreen();
                    break;
            }


        }
    }

    public Subscribed subscribedlogin() {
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

        return Subscribed.login(users, email, password);
    }

    public Administrator administratorlogin() {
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

        return Administrator.login(users, email, password);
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
        users.add(currentUser);
    }

    public Visitor newVisistor() {
        System.out.println("Welcome Visitor! You can listen to music but you won't be able to create playlists or view subscription details. Enjoy!");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return new Visitor();
    }

}

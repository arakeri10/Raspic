package fr.arakeri10.raspik.software;

import fr.arakeri10.raspik.artist.Group;
import fr.arakeri10.raspik.artist.Solo;
import fr.arakeri10.raspik.data.fileManager.FileManager;
import fr.arakeri10.raspik.data.serializer.Serializer;
import fr.arakeri10.raspik.gui.Menu;
import fr.arakeri10.raspik.ressouces.Choice;
import fr.arakeri10.raspik.songs.Albums;
import fr.arakeri10.raspik.songs.Playlist;
import fr.arakeri10.raspik.users.Administrator;
import fr.arakeri10.raspik.users.Subscribed;
import fr.arakeri10.raspik.users.User;
import fr.arakeri10.raspik.users.Visitor;

import javax.management.MalformedObjectNameException;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

public class Software {

    private ArrayList<User> users;
    private User currentUser;
    private ArrayList<Albums> albums;
    private ArrayList<Playlist> playlists;
    private ArrayList<Group> groups;
    private ArrayList<Solo> solos;
    private Visitor visitors;

    private FileManager fileManager = new FileManager();

    private Serializer serializer = new Serializer();

    private File directory = new File("Data");
    private HashMap<String, String> files = new HashMap<>();

    private Choice choice = Choice.MAIN_MENU;

    public Software() {
        this.users = new ArrayList<>();
        this.albums = new ArrayList<>();
        this.playlists = new ArrayList<>();
        this.groups = new ArrayList<>();
        this.solos = new ArrayList<>();

        this.users.add(new Administrator("toto@tata.com", "toto"));

        initFile();

    }

    public void run() {
        Menu.clearScreen();
        while (choice != Choice.EXIT) {
            switch (choice) {
                case MAIN_MENU:
                    mainMenu();
                    Menu.clearScreen();
                    break;
                case ADMIN_MENU:
                    Menu.clearScreen();
                    Menu.showAdminMenu();
                    break;
                case SUBSCRIBED_MENU:
                    Menu.clearScreen();
                    Menu.showSubscribedMenu();
                    break;
                case VISITOR_MENU:
                    Menu.clearScreen();
                    Menu.showVisitorMenu();
                    break;
                case ADMIN_LOGIN:
                    administratorlogin();
                    Menu.clearScreen();
                    choice = Choice.ADMIN_MENU;
                    break;
                case SUBSCRIBED_LOGIN:
                    subscribedlogin();
                    Menu.clearScreen();
                    choice = Choice.SUBSCRIBED_MENU;
                    break;
                case VISITOR_LOGIN:
                    newVisistor();
                    choice = Choice.VISITOR_MENU;
                    Menu.clearScreen();
                    break;
                case NEW_SUBSCRIPTION_MENU:
                    createAccount();
                    Menu.clearScreen();
                    choice = Choice.SUBSCRIBED_MENU;
                    break;
                case EXIT:
                    Menu.clearScreen();
                    System.exit(0);
                    break;
                default:
                    choice = Choice.MAIN_MENU;
                    Menu.clearScreen();
                    break;
            }

        }
        users.forEach(user -> {
            if (user instanceof Subscribed) {
                Subscribed subscribed = (Subscribed) user;
                fileManager.getJsonManager().save(new File(this.getDirectory(), files.get("Subscribed") + subscribed.getPseudo() + ".json"), serializer.getSubscribedSerializer().serialize(subscribed));
            } else if (user instanceof Administrator) {
                Administrator administrator = (Administrator) user;
                fileManager.getJsonManager().save(new File(this.getDirectory(), files.get("Administrator") + administrator.getPseudo() + ".json"), serializer.getAdministratorSerializer().serialize(administrator));
            }
        });

    }

    private void subscribedlogin() {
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

    private void administratorlogin() {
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
        choice = Choice.ADMIN_MENU;
    }

    private void createAccount() {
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

    private void newVisistor() {
        System.out.println("Welcome Visitor! You can listen to music but you won't be able to create playlists or view subscription details. Enjoy!");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        visitors = new Visitor();
    }

    private void mainMenu() {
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

    public File getDirectory() {
        return this.directory;
    }

    private void initFile() {

        files.put("Subscribed", "user/Subscribed/");
        files.put("Administrator", "user/Administrator/");
        files.put("Tracks", "song/Tracks/");
        files.put("Albums", "song/Albums/");
        files.put("Playlist", "song/Playlist/");
        files.put("Solo", "artist/Solo/");
        files.put("Group", "artist/Group/");

        files.forEach((key, value) -> {
            System.out.println("Initializing " + key + " directory...");
            if (!new File(this.getDirectory(), value).exists()) {
                System.out.println("Creating " + key + " directory...");
                new File(this.getDirectory(), value).mkdirs();
            }
        });

    }

}

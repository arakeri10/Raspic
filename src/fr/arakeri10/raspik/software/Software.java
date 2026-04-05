package fr.arakeri10.raspik.software;

import fr.arakeri10.raspik.Artist.Group;
import fr.arakeri10.raspik.Artist.Solo;
import fr.arakeri10.raspik.Songs.Albums;
import fr.arakeri10.raspik.Songs.Playlist;
import fr.arakeri10.raspik.Users.Administrator;import fr.arakeri10.raspik.Users.Subscribed;import fr.arakeri10.raspik.Users.User;
import fr.arakeri10.raspik.Users.Visitor;

import java.util.ArrayList;

public class Software {

    private ArrayList<User> users;
    private User currentUser;
    private ArrayList<Albums> albums;
    private ArrayList<Playlist> playlists;
    private ArrayList<Group> groups;
    private ArrayList<Solo> solos;
    private Visitor visitors;

    public  Software() {
        this.users = new ArrayList<>();
        this.albums = new ArrayList<>();
        this.playlists = new ArrayList<>();
        this.groups = new ArrayList<>();
        this.solos = new ArrayList<>();
    }

    public void run(){
        Menu.clearScreen();
        Menu.showMainMenu();
    }

    public Subscribed subscribedlogin(){
        System.out.println("Login Menu:");
        System.out.print("Enter your email: ");
        String email;
        do {
            email = Menu.getStringValue();
            if (email.isEmpty() || email.isBlank() || !User.isValidEmail(email)) System.out.println("Invalid email format. Please enter a valid email: ");
        } while (email.isEmpty() || email.isBlank() || !User.isValidEmail(email));

        System.out.print("Enter your password: ");
        String password;
        do {
            password = Menu.getStringValue();
        } while (password.isEmpty() || password.isBlank());

        return Subscribed.login(users, email, password);
    }

    public Administrator  administratorlogin(){
        System.out.println("Login Menu:");
        System.out.print("Enter your email: ");
        String email;
        do {
            email = Menu.getStringValue();
            if (email.isEmpty() || email.isBlank() || !User.isValidEmail(email)) System.out.println("Invalid email format. Please enter a valid email: ");
        } while (email.isEmpty() || email.isBlank() || !User.isValidEmail(email));

        System.out.print("Enter your password: ");
        String password;
        do {
            password = Menu.getStringValue();
        } while (password.isEmpty() || password.isBlank());

        return Administrator.login(users, email, password);
    }

     public void createAccount(){
        System.out.println("Create Account Menu:");
        System.out.print("Enter your first name: ");
        String firstName;
        do {
            firstName = Menu.getStringValue();
        } while (firstName.isEmpty() || firstName.isBlank());

        System.out.print("Enter your last name: ");
        String lastName;
        do {
            lastName = Menu.getStringValue();
        } while (lastName.isEmpty() || lastName.isBlank());

        System.out.print("Enter your email: ");
        String email;
        do {
            email = Menu.getStringValue();
            if (email.isEmpty() || email.isBlank() || !User.isValidEmail(email)) System.out.println("Invalid email format. Please enter a valid email: ");
        } while (email.isEmpty() || email.isBlank() || !User.isValidEmail(email));

        System.out.print("Enter your pseudo: ");
        String pseudo;
        do {
            pseudo = Menu.getStringValue();
        } while (pseudo.isEmpty() || pseudo.isBlank());

        System.out.print("Enter your password: ");
        String password;
        do {
            password = Menu.getStringValue();
        } while (password.isEmpty() || password.isBlank());

         users.add(new Subscribed(firstName, lastName, email, pseudo, password));
    }

    public void newVisistor(){
        System.out.println("Welcome Visitor! You can listen to music but you won't be able to create playlists or view subscription details. Enjoy!");
        this.visitors = new Visitor();


    }

}

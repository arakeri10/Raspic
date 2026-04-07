package fr.arakeri10.raspik.software;

import fr.arakeri10.raspik.gui.Menu;
import fr.arakeri10.raspik.ressouces.Choice;
import fr.arakeri10.raspik.users.Administrator;
import fr.arakeri10.raspik.users.Subscribed;
import fr.arakeri10.raspik.users.User;
import fr.arakeri10.raspik.users.Visitor;

import java.util.ArrayList;
import java.util.concurrent.Flow;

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

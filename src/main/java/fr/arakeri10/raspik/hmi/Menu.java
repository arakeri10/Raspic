package fr.arakeri10.raspik.hmi;

import fr.arakeri10.raspik.users.Subscribed;
import fr.arakeri10.raspik.users.Visitor;

import java.util.Scanner;

public class Menu {

    private static final Scanner scanner = new Scanner(System.in);

    public static int getIntValue(){
        try {
            return scanner.nextInt();
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static String getStringValue(){
        return scanner.nextLine();
    }

    public static void showMainMenu() {

        System.out.println("Welcome to Raspik!\n");
        System.out.println("Menu:");
        System.out.println("1. login");
        System.out.println("2. Create an account");
        System.out.println("3. Simple Visitor");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void showMainMenu(String name) {

        System.out.println("Welcome to " + name + "!\n");
        System.out.println("Menu:");
        System.out.println("1. login");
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
        System.out.println("3. Manage your playlist");
        System.out.println("4. View your history");
        System.out.println("5. log out");
        System.out.print("Enter your choice: ");
    }

    public static void showAdminMenu() {
        System.out.println("Admin Menu:");
        System.out.println("1. Manage artists");
        System.out.println("2. Manage albums");
        System.out.println("3. Manage tracks");
        System.out.println("4. View statistics");
        System.out.println("5. log out");
        System.out.print("Enter your choice: ");
    }

    public static void showCatalogueMenu(Visitor visitor) {
        System.out.println("Catalogue Menu:");
        System.out.println("1. Find an track");
        System.out.println("2. Find an album");
        System.out.println("3. Find an artist");
        System.out.println("4. Find a group");
        System.out.println("5. Return to Visitor Menu");
    }

    public static void showCatalogueMenu(Subscribed subscribed) {
        System.out.println("Catalogue Menu:");
        System.out.println("1. Find an track");
        System.out.println("2. Find an album");
        System.out.println("3. Find an artist");
        System.out.println("4. Find a group");
        System.out.println("5. Return to Subscriber Menu");
    }

    public static void clearScreen() {
        if (System.getProperty("os.name").contains("Windows")) executeCommand("cls");
        else executeCommand("clear");
    }

    public static void executeCommand(String command) {
        try {
            Process p;
            if (System.getProperty("os.name").toLowerCase().startsWith("win")) p = new ProcessBuilder("cmd.exe", "/c", command).inheritIO().start();
            else p = new ProcessBuilder("bash", "-c", command).inheritIO().start();
            p.waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

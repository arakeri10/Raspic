package fr.arakeri10.raspik.software;

public class Menu {

    public static void selectMainMenu(){

        int choice = 0;
        while (choice != 4) {

            showMainMenu();

            try {
                choice = Integer.parseInt(System.console().readLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    showLoginMenu();
                    break;
                case 2:
                    showSubscribedMenu();
                    break;
                case 3:
                    showVisitorMenu();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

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

    public static void showVisitorMenu() {
        System.out.println("Visitor Menu:");
        System.out.println("1. Listen to music");
        System.out.println("2. Return to main menu");
        System.out.print("Enter your choice: ");
    }

        public static void showSubscribedMenu() {
            System.out.println("Subscribed Menu:");
            System.out.println("1. Listen to music");
            System.out.println("2. View subscription details");
            System.out.println("3. Return to main menu");
            System.out.print("Enter your choice: ");
        }

        public static void showLoginMenu() {
            System.out.println("Login Menu:");
            System.out.print("Enter your email: ");
            String email = System.console().readLine();
            System.out.print("Enter your password: ");
            String password = System.console().readLine();

        }
}

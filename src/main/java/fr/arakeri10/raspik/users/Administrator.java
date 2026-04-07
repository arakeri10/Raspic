package fr.arakeri10.raspik.users;

import java.util.ArrayList;

public class Administrator extends User {

    public Administrator() {
        super("admin", "admin", "admin@raspic.fr", "admin", "admin");
    }

    public Administrator(String firstName, String lastName, String email, String pseudo, String password) {
        super(firstName, lastName, email, pseudo, password);
    }

    public Administrator(String email, String password) {
        super("admin", "admin", email, "admin", password);
    }

    public static Administrator login(ArrayList<User> users, String email, String password) {
        for (User user : users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(String.valueOf(password.hashCode()))) {
                if (user instanceof Administrator) {
                    System.out.println("Admin found");
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    return (Administrator) user;
                }
            }
        }
        System.out.println("Admin not found");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return null;
    }


}

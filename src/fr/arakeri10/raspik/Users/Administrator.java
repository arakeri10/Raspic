package fr.arakeri10.raspik.Users;

import java.util.ArrayList;

public class Administrator extends User {

    public Administrator() {
        super("admin", "admin", "admin@raspic.fr", "admin", "admin");
    }

    public Administrator(String firstName, String lastName, String email, String pseudo, String password) {
        super(firstName, lastName, email, pseudo, password);
    }

    public static Administrator login(ArrayList<User> users, String email, String password) {
        for (User user : users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(String.valueOf(password.hashCode()))) {
                if (user instanceof Administrator) {
                    return (Administrator) user;
                }
            }
        }
        return null;
    }


}

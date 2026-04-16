package fr.arakeri10.raspik.users;

import java.util.ArrayList;

public class Administrator extends User {

    /* Constructeur par défaut */
    public Administrator() {
        super("admin", "admin", "admin@raspic.fr", "admin", "admin");
    }

    /* Constructeur complet */
    public Administrator(String firstName, String lastName, String email, String pseudo, String password) {
        super(firstName, lastName, email, pseudo, password);
    }

    /* Constructeur simplifié pour créer un admin avec email et mot de passe */
    public Administrator(String email, String password) {
        super("admin", "admin", email, "admin", password);
    }

    /* Connexion d'un administrateur */
    public static Administrator login(ArrayList<User> users, String email, String password) {
        for (User user : users) {

            /* Vérification email et mot de passe */
            if (user.getEmail().equals(email) && user.getPassword().equals(String.valueOf(password.hashCode()))) {

                /* Vérification du type administrateur */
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

        /* Aucun administrateur trouvé */
        System.out.println("Admin not found");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}

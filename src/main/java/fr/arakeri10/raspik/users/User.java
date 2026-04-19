package fr.arakeri10.raspik.users;

import java.util.ArrayList;

public abstract class User {

    /* Compteur du nombre d'utilisateurs */
    protected static int userID = 0;

    /* Attributs de notre classe User */
    private String firstName;      /* Prénom de l'utilisateur */
    private String lastName;       /* Nom de l'utilisateur */
    private String email;          /* Email de l'utilisateur */
    private String pseudo;         /* Pseudo de l'utilisateur */
    private String password;       /* Mot de passe hashé */

    /* Constructeur pour créer un utilisateur */
    public User(String firstName, String lastName, String email, String pseudo, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.pseudo = pseudo;
        this.password = String.valueOf(password.hashCode());
        userID++;                  /* Incrémentation du compteur */
    }

    /* Récupération des valeurs des attributs */
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPseudo() { return pseudo; }
    public String getPassword() { return password; }

    /* Modification des attributs */
    protected void setFirstName(String firstName) { this.firstName = firstName; }
    protected void setLastName(String lastName) { this.lastName = lastName; }
    protected void setEmail(String email) { this.email = email; }
    protected void setPseudo(String pseudo) { this.pseudo = pseudo; }
    protected void setPassword(String password) { this.password = password; }

    /* Vérifie si l'email respecte le bon format */
    public static boolean isValidEmail(String email) {
        return email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    }

    /* Vérifie si le mot de passe respecte les règles */
    public static boolean isValidPassword(String password) {
        if (password.length() < 8) return false;

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUppercase = true;
            else if (Character.isLowerCase(c)) hasLowercase = true;
            else if (Character.isDigit(c)) hasDigit = true;
        }

        return hasUppercase && hasLowercase && hasDigit;
    }

    /* Vérifie si l'email correspond */
    protected boolean verifyEmail(String email) { 
        return this.email.equals(email); 
    }

    /* Vérifie si le mot de passe correspond */
    protected boolean verifyPassword(String password) { 
        return this.password.equals(String.valueOf(password.hashCode())); 
    }

    /* Retourne l'identifiant utilisateur */
    public int getUserID() { 
        return userID; 
    }

    /* Synchronisation du compteur après chargement des utilisateurs */
    public static void syncCounter(ArrayList<User> loaded) {
        userID = loaded.size();
    }

    /* Affichage des informations de l'utilisateur */
    @Override
    public String toString() {
        return "User{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", pseudo='" + pseudo + '\'' +
                '}';
    }
}

package fr.arakeri10.raspik.Users;

public class Administrator extends User {

    public Administrator() {
        super("admin", "admin", "admin@raspic.fr", "admin", "admin");
    }

    public Administrator(String firstName, String lastName, String email, String pseudo, String password) {
        super(firstName, lastName, email, pseudo, password);
    }

    public Administrator login(String email, String password) {
        if (this.verifyEmail(email) && this.verifyPassword(password)) return this;
        else return null;
    }


}

package fr.arakeri10.raspik.Users;

public class Subscribed extends User {

    public Subscribed(){
        super("User", "User", "", "User", "User");
    }

    public Subscribed(String firstName, String lastName, String email, String pseudo, String password) {
        super(firstName, lastName, email, pseudo, password);
    }

    public Subscribed login(String email, String password) {
        if (this.verifyEmail(email) && this.verifyPassword(password)) return this;
        else return null;
    }
}

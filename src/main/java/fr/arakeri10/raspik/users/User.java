package fr.arakeri10.raspik.users;

public abstract class User {

    protected static int userID = 0;

    private String firstName;
    private String lastName;
    private String email;
    private String pseudo;
    private String password;

    public User(String firstName, String lastName, String email, String pseudo, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.pseudo = pseudo;
        this.password = String.valueOf(password.hashCode());
        userID++;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPseudo() {
        return pseudo;
    }

    public String getPassword() {
        return password;
    }

    protected void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    protected void setLastName(String lastName) {
        this.lastName = lastName;
    }

    protected void setEmail(String email) {
        this.email = email;
    }

    protected void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    protected void setPassword(String password) {
        this.password = password;
    }

    public static boolean isValidEmail(String email) {
        return email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
    }

    public static boolean isValidPassword(String password) {
        if (password.length() < 8) {
            return false;
        }
        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            } else if (Character.isLowerCase(c)) {
                hasLowercase = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            }
        }
        return hasUppercase && hasLowercase && hasDigit;
    }

    protected boolean verifyEmail(String email) {
        return this.email.equals(email);
    }

    protected boolean verifyPassword(String password) {
        return this.password.equals(String.valueOf(password.hashCode()));
    }

    @Override
    public String toString() {
        return "User{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", pseudo='" + pseudo + '\'' +
                '}';
    }

    public int getUserID() {
        return userID;
    }

}

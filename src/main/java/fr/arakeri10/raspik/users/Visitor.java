package fr.arakeri10.raspik.users;

public class Visitor {

    private int listenRemaining;
    private static int userID = 0;

    public Visitor() {
        this.listenRemaining = 5;
        userID++;
    }

    public int getListenRemaining() {
        return listenRemaining;
    }

    public void decreaseListenRemaining() {
        if (listenRemaining > 0) {
            listenRemaining--;
        }
    }

    public void resetListenRemaining() {
        listenRemaining = 5;
    }

    public int getUserID() {
        return userID;
    }

}

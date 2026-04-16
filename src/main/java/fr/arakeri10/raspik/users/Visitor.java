package fr.arakeri10.raspik.users;

public class Visitor {

    /* Nombre d'écoutes restantes */
    private int listenRemaining;

    /* Compteur des visiteurs */
    private static int userID = 0;

    /* Création d'un visiteur */
    public Visitor() {
        this.listenRemaining = 5;
        userID++;                     
    }

    /* Récupération des écoutes restantes */
    public int getListenRemaining() {
        return listenRemaining;
    }

    /* Décrémente une écoute */
    public void decreaseListenRemaining() {
        if (listenRemaining > 0) {
            listenRemaining--;
        }
    }

    /* Réinitialise les écoutes */
    public void resetListenRemaining() {
        listenRemaining = 5;
    }

    /* Retourne l'id du visiteur */
    public int getUserID() {
        return userID;
    }

}

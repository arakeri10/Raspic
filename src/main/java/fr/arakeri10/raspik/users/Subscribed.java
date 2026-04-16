package fr.arakeri10.raspik.users;

import fr.arakeri10.raspik.songs.Playlist;
import fr.arakeri10.raspik.songs.Track;

import java.util.ArrayList;

public class Subscribed extends User {

    /* Playlists créées par l'utilisateur */
    private final ArrayList<Playlist> playlists;

    /* Historique des morceaux écoutés */
    private final ArrayList<Track> history;

    /* Constructeur par défaut pour un abonné générique */
    public Subscribed(){
        super("User", "User", "", "User", "User");
        playlists = new ArrayList<>();
        history = new ArrayList<>();
    }

    /* Constructeur simplifié avec email et mot de passe */
    public Subscribed(String email, String password){
        super("User", "User", email, "User", password);
        playlists = new ArrayList<>();
        history = new ArrayList<>();
    }

    /* Constructeur complet pour un abonné personnalisé */
    public Subscribed(String firstName, String lastName, String email, String pseudo, String password) {
        super(firstName, lastName, email, pseudo, password);
        history = new ArrayList<>();
        playlists = new ArrayList<>();
    }

    /* Connexion d'un utilisateur abonné */
    public static Subscribed login(ArrayList<User> users, String email, String password) {
        for (User user : users) {

            /* Vérification email et mot de passe */
            if (user.getEmail().equals(email) && user.getPassword().equals(String.valueOf(password.hashCode()))) {

                /* Vérification du type abonné */
                if (user instanceof Subscribed) {
                    System.out.println("Subscribed found");
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    return (Subscribed) user;
                }
            }
        }

        /* Aucun abonné trouvé */
        System.out.println("Subscribed user not found");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    /* Récupération de l'historique */
    public ArrayList<Track> getHistory() {
        return history;
    }

    /* Récupération des playlists */
    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }

    /* Ajout d'une playlist */
    public void addPlaylist(Playlist playlist) {
        playlists.add(playlist);
    }
}

package fr.arakeri10.raspik.data.fileManager;

/**
 * Gère l'accès aux fichiers du programme.
 * Cette classe contient simplement un JsonManager utilisé pour lire et écrire les données.
 */
public class FileManager {

    /** Gestionnaire JSON utilisé pour lire et écrire les données */
    private JsonManager jsonManager;

    /**
     * Constructeur.
     * Initialise le FileManager avec un JsonManager prêt à l'emploi.
     */
    public FileManager() {
        this.jsonManager = new JsonManager();
    }

    /**
     * Retourne le gestionnaire JSON.
     *
     * @return JsonManager utilisé par le FileManager
     */
    public JsonManager getJsonManager() {
        return jsonManager;
    }

}


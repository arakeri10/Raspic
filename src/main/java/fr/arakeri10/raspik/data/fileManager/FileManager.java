package fr.arakeri10.raspik.data.fileManager;

public class FileManager {

    /* Attributs de notre classe FileManager */
    private JsonManager jsonManager;          /* Gestionnaire JSON utilisé pour lire/écrire les données */

    /* Constructeur : Pour créer un FileManager, on initialise simplement le JsonManager */
    public FileManager() {
        this.jsonManager = new JsonManager();
    }

    /* Récupération du gestionnaire JSON */
    public JsonManager getJsonManager() {
        return jsonManager;
    }

}

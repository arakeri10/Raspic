package fr.arakeri10.raspik.data.fileManager;

public class FileManager {

    private JsonManager jsonManager;

    public FileManager() {
        this.jsonManager = new JsonManager();
    }

    public JsonManager getJsonManager() {
        return jsonManager;
    }

}

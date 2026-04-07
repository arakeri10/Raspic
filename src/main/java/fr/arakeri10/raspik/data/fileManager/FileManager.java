package fr.arakeri10.raspik.data.fileManager;

public class FileManager {

    private JsonManager jsonManager;
    private BinaryManager binaryManager;

    public FileManager() {
        this.jsonManager = new JsonManager();
        this.binaryManager = new BinaryManager();
    }

    public JsonManager getJsonManager() {
        return jsonManager;
    }

    public BinaryManager getBinaryManager() {
        return binaryManager;
    }
}

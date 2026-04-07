package fr.arakeri10.raspik.data.fileManager;

import java.io.*;

public class JsonManager {

    public void createFile(File file) throws IOException {
        if (!file.exists()) {
            if (!file.getParentFile().mkdirs() && !file.createNewFile()) {
                System.out.println("Je n'ai pas pu créer le fichier.");
            }
        }
    }

    public void save(File file, String text) {
        final FileWriter fw;
        try {
            if (!file.exists()) createFile(file);
            fw = new FileWriter(file);
            fw.write(text);
            fw.flush();
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String loadContent(File file) {
        if (file.exists()){
            try {
                final BufferedReader reader = new BufferedReader(new FileReader(file));
                final StringBuilder text = new StringBuilder();
                String line;
                while((line = reader.readLine()) != null){
                    text.append(line);
                }
                reader.close();
                return text.toString();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return "";
    }
}
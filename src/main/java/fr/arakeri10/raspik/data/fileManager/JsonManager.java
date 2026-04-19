package fr.arakeri10.raspik.data.fileManager;

import java.io.*;

/**
 * Gère la création, la sauvegarde et le chargement de fichiers JSON.
 * Toutes les opérations de lecture/écriture sont centralisées ici.
 */
public class JsonManager {

    /**
     * Crée un fichier JSON s'il n'existe pas déjà.
     * Si le dossier parent n'existe pas, il est créé automatiquement.
     *
     * @param file Fichier à créer
     * @throws IOException Si la création du fichier échoue
     */
    public void createFile(File file) throws IOException {
        if (!file.exists()) {
            if (!file.getParentFile().mkdirs() && !file.createNewFile()) {
                System.out.println("Je n'ai pas pu créer le fichier.");
            }
        }
    }

    /**
     * Sauvegarde du texte dans un fichier JSON.
     * Le fichier est créé s'il n'existe pas encore.
     *
     * @param file Fichier dans lequel écrire
     * @param text Contenu à sauvegarder
     */
    public void save(File file, String text) {
        final FileWriter fw;
        try {
            if (!file.exists()) createFile(file);     // Création du fichier s'il n'existe pas déjà
            fw = new FileWriter(file);                // Ouverture du fichier en écriture
            fw.write(text);                           // Écriture du contenu
            fw.flush();                               // Vidage du buffer
            fw.close();                               // Fermeture du fichier
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Charge le contenu d'un fichier JSON sous forme de chaîne.
     * Si le fichier n'existe pas, une chaîne vide est retournée.
     *
     * @param file Fichier à lire
     * @return Contenu du fichier ou chaîne vide si le fichier n'existe pas
     */
    public String loadContent(File file) {
        if (file.exists()){
            try {
                final BufferedReader reader = new BufferedReader(new FileReader(file));  // Lecture ligne par ligne
                final StringBuilder text = new StringBuilder();
                String line;

                while((line = reader.readLine()) != null){   // On lit chaque ligne du fichier
                    text.append(line);
                }

                reader.close();                              // Fermeture du lecteur
                return text.toString();                      // Retourne tout le texte du fichier

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return "";                                           // Retourne une chaîne vide si le fichier n'existe pas
    }
}

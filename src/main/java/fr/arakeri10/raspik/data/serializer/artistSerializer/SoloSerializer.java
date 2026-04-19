package fr.arakeri10.raspik.data.serializer.artistSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.artist.Solo;

/**
 * Sérialise et désérialise les objets Solo en JSON.
 * Utilise une instance Gson configurée pour gérer l'affichage et les valeurs null.
 */
public class SoloSerializer {

    /** Instance Gson utilisée pour sérialiser et désérialiser */
    private final Gson gson;

    /**
     * Constructeur.
     * Initialise simplement l'instance Gson utilisée par le serializer.
     */
    public SoloSerializer() {
        this.gson = createGsonInstance();
    }

    /**
     * Crée et configure une instance Gson.
     * Active l'affichage formaté, la sérialisation des valeurs null
     * et désactive l'échappement HTML.
     *
     * @return Instance Gson configurée
     */
    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()             // Affichage JSON
                .serializeNulls()                // Sérialise aussi les valeurs null
                .disableHtmlEscaping()           // Désactive l'échappement HTML
                .create();
    }

    /**
     * Sérialise un objet Solo en JSON.
     *
     * @param solo Artiste solo à sérialiser
     * @return Représentation JSON de l'artiste
     */
    public String serialize(Solo solo){
        return this.gson.toJson(solo);
    }

    /**
     * Désérialise une chaîne JSON en objet Solo.
     *
     * @param json Texte JSON représentant un artiste solo
     * @return Objet Solo obtenu depuis le JSON
     */
    public Solo deserialize(String json){
        return this.gson.fromJson(json, Solo.class);
    }
}

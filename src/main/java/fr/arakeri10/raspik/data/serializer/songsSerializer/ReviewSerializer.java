package fr.arakeri10.raspik.data.serializer.songsSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.songs.Review;

/**
 * Sérialise et désérialise les objets Review en JSON.
 * Utilise une instance Gson configurée pour gérer l'affichage et les valeurs null.
 */
public class ReviewSerializer {

    /** Instance Gson utilisée pour sérialiser et désérialiser */
    private final Gson gson;

    /**
     * Constructeur.
     * Initialise simplement l'instance Gson utilisée par le serializer.
     */
    public ReviewSerializer() {
        this.gson = createGsonInstance();
    }

    /**
     * Crée et configure une instance Gson.
     * Active l'affichage formaté, la sérialisation des valeurs null
     * et désactive l'échappement HTML.
     *
     * @return Instance Gson configurée
     */
    private Gson createGsonInstance() {
        return new GsonBuilder()
                .setPrettyPrinting()             // Affichage JSON
                .serializeNulls()                // Sérialise aussi les valeurs null
                .disableHtmlEscaping()           // Désactive l'échappement HTML
                .create();
    }

    /**
     * Sérialise un objet Review en JSON.
     *
     * @param review Review à sérialiser
     * @return Représentation JSON de la review
     */
    public String serialize(Review review) {
        return this.gson.toJson(review);
    }

    /**
     * Désérialise une chaîne JSON en objet Review.
     *
     * @param json Texte JSON représentant une review
     * @return Objet Review obtenu depuis le JSON
     */
    public Review deserialize(String json) {
        return this.gson.fromJson(json, Review.class);
    }
}

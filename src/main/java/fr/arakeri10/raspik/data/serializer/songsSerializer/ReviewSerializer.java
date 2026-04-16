package fr.arakeri10.raspik.data.serializer.songsSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.songs.Review;

public class ReviewSerializer {

    /* Attributs de notre classe ReviewSerializer */
    private final Gson gson;                     /* Instance Gson utilisée pour sérialiser et désérialiser */

    /* Constructeur : Pour créer un ReviewSerializer, on initialise simplement l'instance Gson */
    public ReviewSerializer() {
        this.gson = createGsonInstance();
    }

    /* Création d'une instance Gson configurée */
    private Gson createGsonInstance() {
        return new GsonBuilder()
                .setPrettyPrinting()             /* Affichage JSON  */
                .serializeNulls()                /* Sérialise aussi les valeurs null */
                .disableHtmlEscaping()           /* Désactive l'échappement HTML */
                .create();
    }

    /* Sérialisation d'un objet Review en JSON */
    public String serialize(Review review) {
        return this.gson.toJson(review);
    }

    /* Désérialisation d'un JSON en objet Review */
    public Review deserialize(String json) {
        return this.gson.fromJson(json, Review.class);
    }
}

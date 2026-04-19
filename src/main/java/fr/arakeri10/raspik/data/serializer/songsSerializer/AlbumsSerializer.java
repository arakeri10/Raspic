package fr.arakeri10.raspik.data.serializer.songsSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.songs.Albums;

/**
 * Sérialise et désérialise les objets Albums en JSON.
 * Utilise une instance Gson configurée pour gérer l'affichage et les valeurs null.
 */
public class AlbumsSerializer {

    /** Instance Gson utilisée pour sérialiser et désérialiser */
    private final Gson gson;

    /**
     * Constructeur.
     * Initialise simplement l'instance Gson utilisée par le serializer.
     */
    public AlbumsSerializer(){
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
     * Sérialise un objet Albums en JSON.
     *
     * @param albums Albums à sérialiser
     * @return Représentation JSON de l'album
     */
    public String serialize(Albums albums){
        return this.gson.toJson(albums);
    }

    /**
     * Désérialise une chaîne JSON en objet Albums.
     *
     * @param json Texte JSON représentant un album
     * @return Objet Albums obtenu depuis le JSON
     */
    public Albums deserialize(String json){
        return this.gson.fromJson(json, Albums.class);
    }
}

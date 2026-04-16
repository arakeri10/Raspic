package fr.arakeri10.raspik.data.serializer.songsSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.songs.Albums;

public class AlbumsSerializer {

    /* Attributs de notre classe AlbumsSerializer */
    private final Gson gson;                     /* Instance Gson utilisée pour sérialiser/désérialiser */

    /* Constructeur : Pour créer un AlbumsSerializer, on initialise simplement l'instance Gson */
    public AlbumsSerializer(){
        this.gson = createGsonInstance();
    }

    /* Création d'une instance Gson configurée (pretty print, nulls, etc.) */
    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()             /* Affichage JSON formaté */
                .serializeNulls()                /* Sérialise aussi les valeurs null */
                .disableHtmlEscaping()           /* Désactive l'échappement HTML */
                .create();
    }

    /* Sérialisation d'un objet Albums en JSON */
    public String serialize(Albums albums){
        return this.gson.toJson(albums);
    }

    /* Désérialisation d'un JSON en objet Albums */
    public Albums deserialize(String json){
        return this.gson.fromJson(json, Albums.class);
    }
}

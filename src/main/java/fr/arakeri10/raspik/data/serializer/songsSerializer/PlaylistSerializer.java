package fr.arakeri10.raspik.data.serializer.songsSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.songs.Playlist;

public class PlaylistSerializer {

    /* Attributs de notre classe PlaylistSerializer */
    private final Gson gson;                     /* Instance Gson utilisée pour sérialiser/désérialiser */

    /* Constructeur : Pour créer un PlaylistSerializer, on initialise simplement l'instance Gson */
    public PlaylistSerializer() {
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

    /* Sérialisation d'un objet Playlist en JSON */
    public String serialize(Playlist playlist){
        return this.gson.toJson(playlist);
    }

    /* Désérialisation d'un JSON en objet Playlist */
    public Playlist deserialize(String json){
        return this.gson.fromJson(json, Playlist.class);
    }

}

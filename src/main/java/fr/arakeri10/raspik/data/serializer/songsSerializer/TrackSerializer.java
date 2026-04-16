package fr.arakeri10.raspik.data.serializer.songsSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.songs.Track;

public class TrackSerializer {

    /* Attributs de notre classe TrackSerializer */
    private final Gson gson;                     /* Instance Gson utilisée pour sérialiser et désérialiser */

    /* Constructeur : Pour créer un TrackSerializer, on initialise simplement l'instance Gson */
    public TrackSerializer() {
        this.gson = createGsonInstance();
    }

    /* Création d'une instance Gson configurée */
    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()             /* Affichage JSON */
                .serializeNulls()                /* Sérialise aussi les valeurs null */
                .disableHtmlEscaping()           /* Désactive l'échappement HTML */
                .create();
    }

    /* Sérialisation d'un objet Track en JSON */
    public String serialize(Track subscribed){
        return this.gson.toJson(subscribed);
    }

    /* Désérialisation d'un JSON en objet Track */
    public Track deserialize(String json){
        return this.gson.fromJson(json, Track.class);
    }
}

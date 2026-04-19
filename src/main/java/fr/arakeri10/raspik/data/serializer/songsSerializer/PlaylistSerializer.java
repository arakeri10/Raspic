package fr.arakeri10.raspik.data.serializer.songsSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.songs.Playlist;

/**
 * Sérialise et désérialise les objets Playlist en JSON.
 * Utilise une instance Gson configurée pour gérer l'affichage et les valeurs null.
 */
public class PlaylistSerializer {

    /** Instance Gson utilisée pour sérialiser et désérialiser */
    private final Gson gson;

    /**
     * Constructeur.
     * Initialise simplement l'instance Gson utilisée par le serializer.
     */
    public PlaylistSerializer() {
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
     * Sérialise un objet Playlist en JSON.
     *
     * @param playlist Playlist à sérialiser
     * @return Représentation JSON de la playlist
     */
    public String serialize(Playlist playlist){
        return this.gson.toJson(playlist);
    }

    /**
     * Désérialise une chaîne JSON en objet Playlist.
     *
     * @param json Texte JSON représentant une playlist
     * @return Objet Playlist obtenu depuis le JSON
     */
    public Playlist deserialize(String json){
        return this.gson.fromJson(json, Playlist.class);
    }

}


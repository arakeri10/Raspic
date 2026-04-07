package fr.arakeri10.raspik.data.serializer.songsSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.songs.Playlist;

public class PlaylistSerializer {

    private final Gson gson;

    public PlaylistSerializer() {
        this.gson = createGsonInstance();
    }

    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();
    }

    public String serialize(Playlist playlist){
        return this.gson.toJson(playlist);
    }

    public Playlist deserialize(String json){
        return this.gson.fromJson(json, Playlist.class);
    }


}

package fr.arakeri10.raspik.data.serializer.songsSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.songs.Albums;

public class AlbumsSerializer {

    private final Gson gson;

    public AlbumsSerializer(){
        this.gson = createGsonInstance();
    }

    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();
    }

    public String serialize(Albums albums){
        return this.gson.toJson(albums);
    }

    public Albums deserialize(String json){
        return this.gson.fromJson(json, Albums.class);
    }
}

package fr.arakeri10.raspik.data.serializer.songsSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.songs.Track;

public class TrackSerializer {

    private final Gson gson;

    public TrackSerializer() {
        this.gson = createGsonInstance();
    }

    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();
    }

    public String serialize(Track subscribed){
        return this.gson.toJson(subscribed);
    }

    public Track deserialize(String json){
        return this.gson.fromJson(json, Track.class);
    }
}

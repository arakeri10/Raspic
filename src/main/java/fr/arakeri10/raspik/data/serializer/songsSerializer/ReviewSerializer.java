package fr.arakeri10.raspik.data.serializer.songsSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.songs.Review;

public class ReviewSerializer {

    private final Gson gson;

    public ReviewSerializer() {
        this.gson = createGsonInstance();
    }

    private Gson createGsonInstance() {
        return new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();
    }

    public String serialize(Review review) {
        return this.gson.toJson(review);
    }

    public Review deserialize(String json) {
        return this.gson.fromJson(json, Review.class);
    }
}

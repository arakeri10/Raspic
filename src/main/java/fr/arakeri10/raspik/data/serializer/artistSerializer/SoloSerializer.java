package fr.arakeri10.raspik.data.serializer.artistSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.artist.Solo;

public class SoloSerializer {

    private final Gson gson;

    public SoloSerializer() {
        this.gson = createGsonInstance();
    }

    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();
    }

    public String serialize(Solo solo){
        return this.gson.toJson(solo);
    }

    public Solo deserialize(String json){
        return this.gson.fromJson(json, Solo.class);
    }
}

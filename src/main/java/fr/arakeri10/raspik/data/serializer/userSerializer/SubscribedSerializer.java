package fr.arakeri10.raspik.data.serializer.userSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.users.Subscribed;

public class SubscribedSerializer {

    private final Gson gson;

    public SubscribedSerializer(){
        this.gson = createGsonInstance();
    }

    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();
    }

    public String serialize(Subscribed subscribed){
        return this.gson.toJson(subscribed);
    }

    public Subscribed deserialize(String json){
        return this.gson.fromJson(json, Subscribed.class);
    }
}
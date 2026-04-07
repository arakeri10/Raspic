package fr.arakeri10.raspik.data.serializer.userSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.users.Administrator;

public class AdministratorSerializer {

    private final Gson gson;

    public AdministratorSerializer(){
        this.gson = createGsonInstance();
    }

    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();
    }

    public String serialize(Administrator administrator){
        return this.gson.toJson(administrator);
    }

    public Administrator deserialize(String json){
        return this.gson.fromJson(json, Administrator.class);
    }
}

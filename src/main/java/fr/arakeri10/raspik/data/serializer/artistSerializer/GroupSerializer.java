package fr.arakeri10.raspik.data.serializer.artistSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.artist.Group;

public class GroupSerializer {

    private final Gson gson;

    public GroupSerializer() {
        this.gson = createGsonInstance();
    }

    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();
    }

    public String serialize(Group group){
        return this.gson.toJson(group);
    }

    public Group deserialize(String json){
        return this.gson.fromJson(json, Group.class);
    }
}

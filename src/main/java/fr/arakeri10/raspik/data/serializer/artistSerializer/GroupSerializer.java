package fr.arakeri10.raspik.data.serializer.artistSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.artist.Group;

public class GroupSerializer {

    /* Attributs de notre classe GroupSerializer */
    private final Gson gson;                     /* Instance Gson utilisée pour sérialiser/désérialiser */

    /* Constructeur : Pour créer un GroupSerializer, on initialise simplement l'instance Gson */
    public GroupSerializer() {
        this.gson = createGsonInstance();
    }

    /* Création d'une instance Gson configurée (pretty print, nulls, etc.) */
    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()             /* Affichage JSON formaté */
                .serializeNulls()                /* Sérialise aussi les valeurs null */
                .disableHtmlEscaping()           /* Désactive l'échappement HTML */
                .create();
    }

    /* Sérialisation d'un objet Group en JSON */
    public String serialize(Group group){
        return this.gson.toJson(group);
    }

    /* Désérialisation d'un JSON en objet Group */
    public Group deserialize(String json){
        return this.gson.fromJson(json, Group.class);
    }
}

package fr.arakeri10.raspik.data.serializer.userSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.users.Subscribed;

public class SubscribedSerializer {

    /* Attributs de notre classe SubscribedSerializer */
    private final Gson gson;                     /* Instance Gson utilisée pour sérialiser et désérialiser */

    /* Constructeur : Pour créer un SubscribedSerializer, on initialise simplement l'instance Gson */
    public SubscribedSerializer(){
        this.gson = createGsonInstance();
    }

    /* Création d'une instance Gson configurée */
    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()             /* Affichage JSON formaté */
                .serializeNulls()                /* Sérialise aussi les valeurs null */
                .disableHtmlEscaping()           /* Désactive l'échappement HTML */
                .create();
    }

    /* Sérialisation d'un objet Subscribed en JSON */
    public String serialize(Subscribed subscribed){
        return this.gson.toJson(subscribed);
    }

    /* Désérialisation d'un JSON en objet Subscribed */
    public Subscribed deserialize(String json){
        return this.gson.fromJson(json, Subscribed.class);
    }
}

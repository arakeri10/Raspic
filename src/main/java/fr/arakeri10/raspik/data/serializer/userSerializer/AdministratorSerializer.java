package fr.arakeri10.raspik.data.serializer.userSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.users.Administrator;

public class AdministratorSerializer {

    /* Attributs de notre classe AdministratorSerializer */
    private final Gson gson;                     /* Instance Gson utilisée pour sérialiser et désérialiser */

    /* Constructeur : Pour créer un AdministratorSerializer, on initialise simplement l'instance Gson */
    public AdministratorSerializer(){
        this.gson = createGsonInstance();
    }

    /* Création d'une instance Gson configurée */
    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()             /* Affichage JSON */
                .serializeNulls()                /* Sérialise aussi les valeurs null */
                .disableHtmlEscaping()           /* Désactive l'échappement HTML */
                .create();
    }

    /* Sérialisation d'un objet Administrator en JSON */
    public String serialize(Administrator administrator){
        return this.gson.toJson(administrator);
    }

    /* Désérialisation d'un JSON en objet Administrator */
    public Administrator deserialize(String json){
        return this.gson.fromJson(json, Administrator.class);
    }
}

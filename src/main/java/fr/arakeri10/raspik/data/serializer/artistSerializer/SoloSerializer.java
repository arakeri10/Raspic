package fr.arakeri10.raspik.data.serializer.artistSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.artist.Solo;

public class SoloSerializer {

    /* Attributs de notre classe SoloSerializer */
    private final Gson gson;                     /* Instance Gson utilisée pour sérialiser/désérialiser */

    /* Constructeur : Pour créer un SoloSerializer, on initialise simplement l'instance Gson */
    public SoloSerializer() {
        this.gson = createGsonInstance();
    }

    /* Création d'une instance Gson configurée  */
    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()             /* Affichage JSON */
                .serializeNulls()                /* Sérialise aussi les valeurs null */
                .disableHtmlEscaping()           /* Désactive l'échappement HTML */
                .create();
    }

    /* Sérialisation d'un objet Solo en JSON */
    public String serialize(Solo solo){
        return this.gson.toJson(solo);
    }

    /* Désérialisation d'un JSON en objet Solo */
    public Solo deserialize(String json){
        return this.gson.fromJson(json, Solo.class);
    }
}

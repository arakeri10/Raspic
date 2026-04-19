package fr.arakeri10.raspik.data.serializer.userSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.users.Administrator;

/**
 * Sérialise et désérialise les objets Administrator en JSON.
 * Utilise une instance Gson configurée pour gérer l'affichage et les valeurs null.
 */
public class AdministratorSerializer {

    /** Instance Gson utilisée pour sérialiser et désérialiser */
    private final Gson gson;

    /**
     * Constructeur.
     * Initialise simplement l'instance Gson utilisée par le serializer.
     */
    public AdministratorSerializer(){
        this.gson = createGsonInstance();
    }

    /**
     * Crée et configure une instance Gson.
     * Active l'affichage formaté, la sérialisation des valeurs null
     * et désactive l'échappement HTML.
     *
     * @return Instance Gson configurée
     */
    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()             // Affichage JSON
                .serializeNulls()                // Sérialise aussi les valeurs null
                .disableHtmlEscaping()           // Désactive l'échappement HTML
                .create();
    }

    /**
     * Sérialise un objet Administrator en JSON.
     *
     * @param administrator Administrateur à sérialiser
     * @return Représentation JSON de l'administrateur
     */
    public String serialize(Administrator administrator){
        return this.gson.toJson(administrator);
    }

    /**
     * Désérialise une chaîne JSON en objet Administrator.
     *
     * @param json Texte JSON représentant un administrateur
     * @return Objet Administrator obtenu depuis le JSON
     */
    public Administrator deserialize(String json){
        return this.gson.fromJson(json, Administrator.class);
    }
}

package fr.arakeri10.raspik.data.serializer.userSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.users.Subscribed;

/**
 * Sérialise et désérialise les objets Subscribed en JSON.
 * Utilise une instance Gson configurée pour gérer l'affichage et les valeurs null.
 */
public class SubscribedSerializer {

    /** Instance Gson utilisée pour sérialiser et désérialiser */
    private final Gson gson;

    /**
     * Constructeur.
     * Initialise simplement l'instance Gson utilisée par le serializer.
     */
    public SubscribedSerializer(){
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
                .setPrettyPrinting()             // Affichage JSON formaté
                .serializeNulls()                // Sérialise aussi les valeurs null
                .disableHtmlEscaping()           // Désactive l'échappement HTML
                .create();
    }

    /**
     * Sérialise un objet Subscribed en JSON.
     *
     * @param subscribed Utilisateur abonné à sérialiser
     * @return Représentation JSON de l'utilisateur
     */
    public String serialize(Subscribed subscribed){
        return this.gson.toJson(subscribed);
    }

    /**
     * Désérialise une chaîne JSON en objet Subscribed.
     *
     * @param json Texte JSON représentant un utilisateur abonné
     * @return Objet Subscribed obtenu depuis le JSON
     */
    public Subscribed deserialize(String json){
        return this.gson.fromJson(json, Subscribed.class);
    }
}

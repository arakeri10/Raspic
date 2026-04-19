package fr.arakeri10.raspik.data.serializer.artistSerializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.arakeri10.raspik.artist.Group;

/**
 * Sérialise et désérialise les objets Group en JSON.
 * Utilise une instance Gson configurée pour gérer l'affichage et les valeurs null.
 */
public class GroupSerializer {

    /** Instance Gson utilisée pour sérialiser et désérialiser les groupes */
    private final Gson gson;

    /**
     * Constructeur.
     * Initialise simplement l'instance Gson utilisée par le serializer.
     */
    public GroupSerializer() {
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
     * Sérialise un objet Group en chaîne JSON.
     *
     * @param group Groupe à sérialiser
     * @return Représentation JSON du groupe
     */
    public String serialize(Group group){
        return this.gson.toJson(group);
    }

    /**
     * Désérialise une chaîne JSON en objet Group.
     *
     * @param json Texte JSON représentant un groupe
     * @return Objet Group obtenu depuis le JSON
     */
    public Group deserialize(String json){
        return this.gson.fromJson(json, Group.class);
    }
}

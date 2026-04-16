package fr.arakeri10.raspik.artist;

import java.util.ArrayList;

public class Group {
    /* Attributs communs à chaque groupe */
    private static int groupID = 0;                   /* Compteur du nombre d'identifiants crée */
    private final int id;                             /* Identifiant du groupe */

    private final ArrayList<Solo> members;            /* Liste des membres du groupe, chaque membre appartient à la classe Solo */
    private final String name;                        /* Nom du groupe */
    private final String description;                 /* Description du groupe */

    /* Constrcuteur : Pour créer un groupe, il faut obligatoirement un nom et une description pour le groupe */
    public Group(String name, String description) {
        this.name = name;
        this.description = description;
        this.members = new ArrayList<>();
        this.id = groupID;
        groupID++;
    }

    /* Récupération des valeurs des attributs du groupe qui est en traind d'être créer*/
    public String getName() { return name; }
    public String getDescription() { return description; }
    public ArrayList<Solo> getMembers() { return members; }

    /* Ajout d'un membre dans le groupe, le membre ajouter doit obligatoirement venir de la classe Solo */
    public void addMember(Solo solo) {
        members.add(solo);
    }

    /* Récupération de l'identifiant du groupe */
    public int getGroupID() { return id; }

    /* Synchronisation du compteur d'identifiants après le chargement des groupes depuis la liste des groupes*/
    public static void syncCounter(ArrayList<Group> loaded) {
        int max = -1;
        for (Group g : loaded) {                 /* On cherche l'identifiant le plus grand étant dans notre liste de groupes chargés */
            if (g.id > max) max = g.id;                  
        }
        groupID = max + 1;                       /* Le prochain groupe qui sera créer, donc chargé dans la liste aura comme identifiant unique 
                                                    le plus grand existant dans la liste avant création du nouveau groupe + 1.*/                   
    }

    /* Affichage de toutes les données du groupe */
    @Override
    public String toString() {
        return "Group{" +
                "members=" + members +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}

package fr.arakeri10.raspik.artist;

import java.util.ArrayList;

/**
 * Représente un groupe d'artistes.
 * Un groupe possède un identifiant, un nom, une description
 * et une liste de membres venant de la classe Solo.
 */
public class Group {

    /** Compteur utilisé pour générer les identifiants des groupes */
    private static int groupID = 0;

    /** Identifiant unique du groupe */
    private final int id;

    /** Liste des membres du groupe (objets Solo) */
    private final ArrayList<Solo> members;

    /** Nom du groupe */
    private final String name;

    /** Description du groupe */
    private final String description;

    /**
     * Crée un groupe avec un nom et une description.
     * Un identifiant unique est attribué automatiquement.
     *
     * @param name Nom du groupe
     * @param description Description du groupe
     */
    public Group(String name, String description) {
        this.name = name;
        this.description = description;
        this.members = new ArrayList<>();
        this.id = groupID;
        groupID++;
    }

    /**
     * Retourne le nom du groupe.
     *
     * @return Nom du groupe
     */
    public String getName() { return name; }

    /**
     * Retourne la description du groupe.
     *
     * @return Description du groupe
     */
    public String getDescription() { return description; }

    /**
     * Retourne la liste des membres du groupe.
     *
     * @return Liste des artistes solo du groupe
     */
    public ArrayList<Solo> getMembers() { return members; }

    /**
     * Ajoute un artiste solo dans le groupe.
     *
     * @param solo Membre à ajouter
     */
    public void addMember(Solo solo) {
        members.add(solo);
    }

    /**
     * Retourne l'identifiant du groupe.
     *
     * @return Identifiant du groupe
     */
    public int getGroupID() { return id; }

    /**
     * Met à jour le compteur d'identifiants après chargement d'une liste de groupes.
     * Permet d'éviter les doublons lors de la création de nouveaux groupes.
     *
     * @param loaded Liste des groupes déjà chargés
     */
    public static void syncCounter(ArrayList<Group> loaded) {
        int max = -1;
        for (Group g : loaded) {
            if (g.id > max) max = g.id;
        }
        groupID = max + 1;
    }

    /**
     * Retourne une représentation textuelle du groupe.
     *
     * @return Informations du groupe
     */
    @Override
    public String toString() {
        return "Group{" +
                "members=" + members +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}

package fr.arakeri10.raspik.artist;

import java.util.ArrayList;

public class Group {

    private static int groupID = 0;
    private final int id;

    private final ArrayList<Solo> members;
    private final String name;
    private final String description;

    public Group(String name, String description) {
        this.name = name;
        this.description = description;
        this.members = new ArrayList<>();
        this.id = groupID;
        groupID++;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public ArrayList<Solo> getMembers() { return members; }

    public void addMember(Solo solo) {
        members.add(solo);
    }

    public int getGroupID() { return id; }

    public static void syncCounter(ArrayList<Group> loaded) {
        int max = -1;
        for (Group g : loaded) {
            if (g.id > max) max = g.id;
        }
        groupID = max + 1;
    }

    @Override
    public String toString() {
        return "Group{" +
                "members=" + members +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}

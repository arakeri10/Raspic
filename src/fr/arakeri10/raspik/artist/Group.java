package fr.arakeri10.raspik.Artist;

import java.util.ArrayList;

public class Group {

    private final ArrayList<Solo> members;
    private final String name;
    private final String description;

    public Group(String name, String description) {
        this.name = name;
        this.description = description;
        this.members = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public ArrayList<Solo> getMembers() {
        return members;
    }

    public void addMember(Solo solo) {
        members.add(solo);
    }
}

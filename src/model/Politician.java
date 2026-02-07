package model;

public class Politician {
    public String id;
    public String name;
    public String party;

    public Politician(String id, String name, String party) {
        this.id = id;
        this.name = name;
        this.party = party;
    }

    @Override
    public String toString() {
        return name + " (" + party + ")";
    }
}

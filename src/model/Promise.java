package model;

public class Promise {
    public String id;
    public String politicianId;
    public String description;
    public String date;
    public String status;

    public Promise(String id, String politicianId, String description, String date, String status) {
        this.id = id;
        this.politicianId = politicianId;
        this.description = description;
        this.date = date;
        this.status = status;
    }

    @Override
    public String toString() {
        return "[" + status + "] " + description; 
    }

    public String titleString() {
        return "[" + status + "] " + description;
    }
}
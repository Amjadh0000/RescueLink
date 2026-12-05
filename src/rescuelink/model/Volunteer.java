package rescuelink.model;
public record Volunteer(String id, String name, String assignedCenter) {
    public String toString(){return id+" | "+name+" | center "+assignedCenter;}
}

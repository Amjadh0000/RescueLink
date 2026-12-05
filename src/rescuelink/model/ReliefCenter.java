package rescuelink.model;
public record ReliefCenter(String id, String name, String location, int capacity) {
    public String toString(){return id+" | "+name+" | "+location+" | capacity "+capacity;}
}

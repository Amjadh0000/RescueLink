package rescuelink.model;
public record Beneficiary(int id, String name, String area, String phone, int familySize) {
    public String toString() { return id+" | "+name+" | "+area+" | "+phone+" | family: "+familySize; }
}

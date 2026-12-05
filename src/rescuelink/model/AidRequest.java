package rescuelink.model;
public class AidRequest {
    public final String id, type; public final int beneficiaryId, priority, quantity;
    private String status="Pending";
    public AidRequest(String id,int beneficiaryId,String type,int priority,int quantity) {
        this.id=id; this.beneficiaryId=beneficiaryId; this.type=type; this.priority=priority; this.quantity=quantity;
    }
    public void complete(){ status="Processed"; }
    public String toString(){return id+" | beneficiary "+beneficiaryId+" | "+type+" x"+quantity+" | priority "+priority+" | "+status;}
}

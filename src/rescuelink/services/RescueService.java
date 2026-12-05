package rescuelink.services;
import rescuelink.model.*;
import rescuelink.structures.*;
public class RescueService {
    public final BinarySearchTree beneficiaries=new BinarySearchTree();
    public final Bag categories=new Bag(20);
    public final SinglyLinkedList archive=new SinglyLinkedList();
    public final CircularLinkedList volunteers=new CircularLinkedList();
    public final Stack history=new Stack(100);
    public final SimpleQueue normal=new SimpleQueue();
    public final PriorityQueue urgent=new PriorityQueue(50);
    public final CircularQueue turns=new CircularQueue(3);
    public final Deque packages=new Deque();
    public final Inventory inventory=new Inventory();
    private int nextRequest=501;
    public RescueService(){for(SupplyItem item:inventory.items)categories.add(item.category());for(ReliefCenter c:inventory.centers)turns.enqueue(c);}
    public void log(String message){if(!history.push(message))System.out.println("Warning: history full; operation not logged. Pop an entry to free space.");}
    public boolean register(Beneficiary b){if(b.id()<=0||b.name().isBlank()||b.area().isBlank()||b.phone().isBlank()||b.familySize()<=0||!beneficiaries.insert(b))return false;log("Registered beneficiary "+b.id());return true;}
    public String create(int id,String type,int priority,int quantity){int item=inventory.itemIndex(type);if(beneficiaries.search(id)==null||item<0||!categories.contains(inventory.items[item].category())||priority<1||priority>3||quantity<=0)return "Error: invalid beneficiary, category, priority or quantity.";AidRequest r=new AidRequest("R"+nextRequest,id,inventory.items[item].category(),priority,quantity);if(priority<3){if(!urgent.enqueue(r))return "Error: priority queue full.";}else normal.enqueue(r);nextRequest++;log("Created "+r.id);return "Created "+r.id+" in "+(priority<3?"Priority Queue":"FIFO Queue");}
    public boolean registerVolunteer(Volunteer v){if(v.id().isBlank()||v.name().isBlank()||inventory.centerIndex(v.assignedCenter())<0||volunteers.contains(v.id()))return false;volunteers.add(v);log("Registered volunteer "+v.id());return true;}
    public String process(){boolean emergency=urgent.peek()!=null;AidRequest r=emergency?urgent.peek():normal.peek();if(r==null)return "Error: no pending requests.";ReliefCenter center=turns.peek();if(center==null)return "Error: no center in distribution queue.";int c=inventory.centerIndex(center.id()),i=inventory.itemIndex(r.type);if(!inventory.distribute(c,i,r.quantity))return "Error: insufficient warehouse stock or center capacity; request remains pending.";if(emergency)urgent.dequeue();else normal.dequeue();r.complete();archive.insert(r);turns.enqueue(turns.dequeue());Volunteer v=volunteers.nextVolunteer();String msg="Processed "+r.id+" -> "+center.id()+" | "+r.quantity+" "+r.type+" | volunteer: "+(v==null?"unassigned":v.id());log(msg);return msg;}
    public String distribute(String center,String type,int quantity){int c=inventory.centerIndex(center),i=inventory.itemIndex(type);if(!inventory.distribute(c,i,quantity))return "Error: invalid distribution, insufficient stock or capacity.";log("Distributed "+quantity+" "+type+" to "+center);return "Distributed "+quantity+" "+type+" to "+center;}
    public boolean addStock(String type,int quantity){if(!inventory.add(inventory.itemIndex(type),quantity))return false;log("Added "+quantity+" "+type);return true;}
    public void seed(){register(new Beneficiary(1001,"Ahmed Ali","North Area","01000000001",5));register(new Beneficiary(1002,"Mariam Saleh","South Area","01000000002",4));register(new Beneficiary(1003,"Omar Hassan","Central Area","01000000003",3));registerVolunteer(new Volunteer("V301","Sara Hassan","C01"));registerVolunteer(new Volunteer("V302","Yousef Ali","C02"));registerVolunteer(new Volunteer("V303","Lina Omar","C03"));}
}

import rescuelink.model.*;
import rescuelink.structures.*;
import rescuelink.services.*;
public class RescueLinkTest {
 static int passed;
 static void check(boolean b,String label){if(!b)throw new AssertionError(label);passed++;System.out.println("PASS | "+label);}
 static AidRequest r(String id,int p){return new AidRequest(id,1001,"Food",p,1);}
 public static void main(String[] args){
  RescueService s=new RescueService();s.seed();
  check(s.register(new Beneficiary(1004,"Nour Ali","North","01000000004",2)),"01 Register beneficiary");
  check(s.beneficiaries.search(1004).name().equals("Nour Ali"),"02 Search registered beneficiary");
  check(!s.register(new Beneficiary(1004,"Duplicate","North","1",2)),"03 Reject duplicate beneficiary ID");
  check(s.create(1001,"Medical",1,5).contains("Priority Queue"),"04 Critical medical request enters priority queue");
  s.create(1002,"Food",3,8);s.create(1003,"Water",3,10);s.create(1002,"Medical",2,3);s.create(1003,"Medical",1,4);
  check(s.urgent.peek().id.equals("R501"),"05 Critical first and equal-priority arrival order");
  int before=s.inventory.available(2);
  check(s.process().contains("R501"),"06 Process first critical request");
  check(s.inventory.available(2)==before-5&&s.inventory.atCenter(0,2)==5,"07 Inventory updated: warehouse -5, North +5");
  check(s.process().contains("R505")&&s.process().contains("R504"),"08 Stable urgent ordering");
  check(s.process().contains("R502")&&s.process().contains("R503"),"09 Normal requests processed FIFO");
  check(s.archive.search("R501")!=null&&s.archive.delete("R501")&&s.archive.search("R501")==null,"10 Archive search and delete");
  check(s.process().startsWith("Error"),"11 Reject processing empty queues");
  check(s.create(9999,"Food",3,1).startsWith("Error"),"12 Reject unknown beneficiary");
  check(!s.addStock("Water",-1),"13 Reject negative inventory quantity");
  s.create(1001,"Water",1,99999);check(s.process().startsWith("Error")&&s.urgent.peek()!=null,"14 Insufficient stock leaves request pending");
  Bag bag=new Bag(2);check(bag.add("Food")&&bag.add("Water")&&!bag.add("Medical")&&bag.contains("food")&&bag.remove("Food")&&!bag.contains("Food"),"15 Bag add/search/remove/full");
  CircularLinkedList rotation=new CircularLinkedList();rotation.add(new Volunteer("V1","A","C01"));rotation.add(new Volunteer("V2","B","C02"));check(rotation.nextVolunteer().id().equals("V1")&&rotation.nextVolunteer().id().equals("V2")&&rotation.nextVolunteer().id().equals("V1"),"16 Circular volunteer rotation wraps");
  Stack stack=new Stack(2);check(stack.pop()==null&&stack.push("first")&&stack.push("second")&&!stack.push("third")&&stack.peek().equals("second")&&stack.pop().equals("second")&&stack.pop().equals("first")&&stack.isEmpty(),"17 Stack LIFO, overflow and underflow");
  CircularQueue cq=new CircularQueue(2);ReliefCenter a=s.inventory.centers[0],b=s.inventory.centers[1],c=s.inventory.centers[2];check(cq.enqueue(a)&&cq.enqueue(b)&&!cq.enqueue(c)&&cq.dequeue()==a&&cq.enqueue(c)&&cq.dequeue()==b&&cq.dequeue()==c&&cq.dequeue()==null,"18 Circular queue reuses slots and handles boundaries");
  Deque d=new Deque();d.addFront("A");d.addRear("B");d.addFront("C");check(d.removeRear().equals("B")&&d.removeFront().equals("C")&&d.removeRear().equals("A")&&d.removeFront()==null,"19 Deque both ends and empty");
  BinarySearchTree tree=new BinarySearchTree();for(int id:new int[]{100,50,150,25,75,125,175})tree.insert(new Beneficiary(id,"Test","Area","1",1));check(tree.traversal(0).equals("25 50 75 100 125 150 175")&&tree.traversal(1).equals("100 50 25 75 150 125 175")&&tree.traversal(2).equals("25 75 50 125 175 150 100"),"20 All three BST traversals");
  PriorityQueue pq=new PriorityQueue(1);check(pq.enqueue(r("A",1))&&!pq.enqueue(r("B",2))&&pq.dequeue().id.equals("A")&&pq.dequeue()==null,"21 Priority queue full and empty");
  SimpleQueue q=new SimpleQueue();q.enqueue(r("A",3));check(q.dequeue().id.equals("A")&&q.dequeue()==null,"22 FIFO empty boundary");
  SinglyLinkedList list=new SinglyLinkedList();list.insert(r("A",3));check(list.delete("A")&&!list.delete("A"),"23 Archive single-node deletion");
  check(s.distribute("C01","Food",5).startsWith("Distributed"),"24 Direct distribution");
  check(!s.inventory.distribute(0,0,5000),"25 Reject excessive distribution");
  System.out.println("ALL "+passed+" CHECKS PASSED");
 }
}

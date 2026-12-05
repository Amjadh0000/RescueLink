package rescuelink.structures;
import rescuelink.model.AidRequest;
public class SimpleQueue {
    private static class Node{AidRequest data;Node next;Node(AidRequest d){data=d;}}
    private Node front,rear;
    public void enqueue(AidRequest r){Node n=new Node(r);if(rear==null)front=n;else rear.next=n;rear=n;}
    public AidRequest dequeue(){if(front==null)return null;AidRequest r=front.data;front=front.next;if(front==null)rear=null;return r;}
    public AidRequest peek(){return front==null?null:front.data;}
    public String display(){StringBuilder b=new StringBuilder();for(Node n=front;n!=null;n=n.next)b.append(n.data).append('\n');return front==null?"(empty)":b.toString();}
}

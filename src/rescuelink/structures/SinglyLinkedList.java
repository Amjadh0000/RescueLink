package rescuelink.structures;
import rescuelink.model.AidRequest;
public class SinglyLinkedList {
    private static class Node { AidRequest data; Node next; Node(AidRequest d){data=d;} }
    private Node head,tail;
    public void insert(AidRequest r){Node n=new Node(r);if(tail==null)head=n;else tail.next=n;tail=n;}
    public AidRequest search(String id){for(Node n=head;n!=null;n=n.next)if(n.data.id.equals(id))return n.data;return null;}
    public boolean delete(String id){Node prev=null;for(Node n=head;n!=null;prev=n,n=n.next){if(n.data.id.equals(id)){if(prev==null)head=n.next;else prev.next=n.next;if(n==tail)tail=prev;return true;}}return false;}
    public String display(){StringBuilder b=new StringBuilder();for(Node n=head;n!=null;n=n.next)b.append(n.data).append('\n');return head==null?"(empty)":b.toString();}
}

package rescuelink.structures;
import rescuelink.model.Volunteer;
public class CircularLinkedList {
    private static class Node{Volunteer data;Node next;Node(Volunteer d){data=d;}}
    private Node tail,current; private int size;
    public boolean contains(String id){Node n=tail==null?null:tail.next;for(int i=0;i<size;i++,n=n.next)if(n.data.id().equalsIgnoreCase(id))return true;return false;}
    public void add(Volunteer v){Node n=new Node(v);if(tail==null){n.next=n;current=n;}else{n.next=tail.next;tail.next=n;}tail=n;size++;}
    public Volunteer nextVolunteer(){if(current==null)return null;Volunteer v=current.data;current=current.next;return v;}
    public String display(){StringBuilder b=new StringBuilder();Node n=current;for(int i=0;i<size;i++,n=n.next)b.append(n.data).append('\n');return size==0?"(empty)":b.toString();}
}

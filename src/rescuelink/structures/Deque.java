package rescuelink.structures;
public class Deque {
    private static class Node{String data;Node next,prev;Node(String d){data=d;}}
    private Node front,rear;
    public void addFront(String s){Node n=new Node(s);n.next=front;if(front==null)rear=n;else front.prev=n;front=n;}
    public void addRear(String s){Node n=new Node(s);n.prev=rear;if(rear==null)front=n;else rear.next=n;rear=n;}
    public String removeFront(){if(front==null)return null;String s=front.data;front=front.next;if(front==null)rear=null;else front.prev=null;return s;}
    public String removeRear(){if(rear==null)return null;String s=rear.data;rear=rear.prev;if(rear==null)front=null;else rear.next=null;return s;}
    public String display(){StringBuilder b=new StringBuilder();for(Node n=front;n!=null;n=n.next)b.append(n.data).append('\n');return front==null?"(empty)":b.toString();}
}

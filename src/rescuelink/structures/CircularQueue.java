package rescuelink.structures;
import rescuelink.model.ReliefCenter;
public class CircularQueue {
    private final ReliefCenter[] items;private int front,size;
    public CircularQueue(int capacity){items=new ReliefCenter[capacity];}
    public boolean enqueue(ReliefCenter c){if(size==items.length)return false;items[(front+size)%items.length]=c;size++;return true;}
    public ReliefCenter dequeue(){if(size==0)return null;ReliefCenter c=items[front];items[front]=null;front=(front+1)%items.length;size--;return c;}
    public ReliefCenter peek(){return size==0?null:items[front];}
    public boolean contains(String id){for(int i=0;i<size;i++)if(items[(front+i)%items.length].id().equalsIgnoreCase(id))return true;return false;}
    public String display(){StringBuilder b=new StringBuilder();for(int i=0;i<size;i++)b.append(items[(front+i)%items.length]).append('\n');return size==0?"(empty)":b.toString();}
}

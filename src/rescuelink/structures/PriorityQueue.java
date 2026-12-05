package rescuelink.structures;
import rescuelink.model.AidRequest;
public class PriorityQueue {
    private final AidRequest[] items;private int size;
    public PriorityQueue(int capacity){items=new AidRequest[capacity];}
    // Stable sorted insertion: shift only strictly lower urgency.
    public boolean enqueue(AidRequest r){if(size==items.length)return false;int i=size;while(i>0&&items[i-1].priority>r.priority){items[i]=items[i-1];i--;}items[i]=r;size++;return true;}
    public AidRequest dequeue(){if(size==0)return null;AidRequest r=items[0];for(int i=1;i<size;i++)items[i-1]=items[i];items[--size]=null;return r;}
    public AidRequest peek(){return size==0?null:items[0];}
    public String display(){StringBuilder b=new StringBuilder();for(int i=0;i<size;i++)b.append(items[i]).append('\n');return size==0?"(empty)":b.toString();}
}

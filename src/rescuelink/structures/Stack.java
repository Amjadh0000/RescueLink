package rescuelink.structures;
public class Stack {
    private final String[] items;private int size;
    public Stack(int capacity){items=new String[capacity];}
    public boolean push(String value){if(size==items.length)return false;items[size++]=value;return true;}
    public String pop(){if(isEmpty())return null;String v=items[--size];items[size]=null;return v;}
    public String peek(){return isEmpty()?null:items[size-1];}
    public boolean isEmpty(){return size==0;}
    public String display(){StringBuilder b=new StringBuilder();for(int i=size-1;i>=0;i--)b.append(items[i]).append('\n');return isEmpty()?"(empty)":b.toString();}
}

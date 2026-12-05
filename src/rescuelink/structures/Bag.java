package rescuelink.structures;
public class Bag {
    private final String[] items; private int size;
    public Bag(int capacity){items=new String[capacity];}
    public boolean add(String item){if(size==items.length)return false;items[size++]=item;return true;}
    public boolean contains(String item){for(int i=0;i<size;i++)if(items[i].equalsIgnoreCase(item))return true;return false;}
    public boolean remove(String item){for(int i=0;i<size;i++)if(items[i].equalsIgnoreCase(item)){items[i]=items[--size];items[size]=null;return true;}return false;}
    public String display(){StringBuilder b=new StringBuilder();for(int i=0;i<size;i++)b.append(items[i]).append('\n');return size==0?"(empty)":b.toString();}
}

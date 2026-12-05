package rescuelink.services;
import rescuelink.model.*;
public class Inventory {
    public final SupplyItem[] items={new SupplyItem("S101","Water","Water"),new SupplyItem("S102","Food","Food"),new SupplyItem("S103","Medicine","Medical"),new SupplyItem("S104","Shelter","Shelter"),new SupplyItem("S105","Clothing","Clothing")};
    public final ReliefCenter[] centers={new ReliefCenter("C01","North Center","North Area",500),new ReliefCenter("C02","South Center","South Area",500),new ReliefCenter("C03","Central Center","Central Area",600)};
    private final int[] stock={300,250,100,80,120};
    private final int[][] centerStock=new int[centers.length][items.length];
    public int itemIndex(String type){for(int i=0;i<items.length;i++)if(items[i].category().equalsIgnoreCase(type)||items[i].name().equalsIgnoreCase(type))return i;return -1;}
    public int centerIndex(String id){for(int i=0;i<centers.length;i++)if(centers[i].id().equalsIgnoreCase(id))return i;return -1;}
    public int available(int item){return stock[item];}
    public int atCenter(int center,int item){return centerStock[center][item];}
    public boolean add(int item,int quantity){if(item<0||item>=stock.length||quantity<=0||quantity>Integer.MAX_VALUE-stock[item])return false;stock[item]+=quantity;return true;}
    public boolean distribute(int center,int item,int quantity){if(center<0||center>=centers.length||item<0||item>=stock.length||quantity<=0||stock[item]<quantity)return false;long used=0;for(int q:centerStock[center])used+=q;if(used+quantity>centers[center].capacity())return false;stock[item]-=quantity;centerStock[center][item]+=quantity;return true;}
    public String display(){StringBuilder b=new StringBuilder(String.format("%-12s %10s %10s %10s %10s %12s%n","Supply","Warehouse","North","South","Central","Total"));for(int i=0;i<items.length;i++){long total=stock[i];for(int[] row:centerStock)total+=row[i];b.append(String.format("%-12s %10d %10d %10d %10d %12d%n",items[i].name(),stock[i],centerStock[0][i],centerStock[1][i],centerStock[2][i],total));}return b.toString();}
}

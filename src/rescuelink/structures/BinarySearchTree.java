package rescuelink.structures;
import rescuelink.model.Beneficiary;
public class BinarySearchTree {
    private static class Node{Beneficiary data;Node left,right;Node(Beneficiary d){data=d;}}
    private Node root;
    public boolean insert(Beneficiary b){if(root==null){root=new Node(b);return true;}Node n=root;while(true){if(b.id()==n.data.id())return false;if(b.id()<n.data.id()){if(n.left==null){n.left=new Node(b);return true;}n=n.left;}else{if(n.right==null){n.right=new Node(b);return true;}n=n.right;}}}
    public Beneficiary search(int id){Node n=root;while(n!=null){if(id==n.data.id())return n.data;n=id<n.data.id()?n.left:n.right;}return null;}
    public String display(){StringBuilder b=new StringBuilder();walk(root,0,true,b);return root==null?"(empty)":b.toString();}
    public String traversal(int order){StringBuilder b=new StringBuilder();walk(root,order,false,b);return b.toString().trim();}
    private void walk(Node n,int order,boolean records,StringBuilder b){if(n==null)return;if(order==1)emit(n,records,b);walk(n.left,order,records,b);if(order==0)emit(n,records,b);walk(n.right,order,records,b);if(order==2)emit(n,records,b);}
    private void emit(Node n,boolean records,StringBuilder b){if(records)b.append(n.data).append('\n');else b.append(n.data.id()).append(' ');}
}

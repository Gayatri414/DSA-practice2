import java.util.LinkedList;
import java.util.Queue;
/*
public class bst {
    public static class  Node {
        int val;
        Node right;
        Node left;

        public Node(int val) {
            this.val = val;
        }
    }
    public static int size(trees.Node root){
        if(root==null)return 0;
        return 1 + size(root.left) + size(root.right);
    }
    public static void bfs(trees.Node root){//iterative way no recursion
        Queue<trees.Node> q=new LinkedList<>();
        if(root!=null) q.add(root);
        while(q.size()>0){
            trees.Node temp=q.peek();

            if(temp.left!=null) q.add(temp.left);
            if(temp.right!=null) q.add(temp.right);
            System.out.println(temp.val+" ");
            q.remove();
        }
    }
    public static void delete(Node root,int target){
       if(root.val>target){
           if(root.left.val==target) root.left=null;
           else delete(root.left,target);
       }else{
           if(root.right.val==target) root.right=null;
           else delete(root.right,target);
       }
    }
    public static void main(String[] args) {
        trees.Node root=new trees.Node(10);
        trees.Node a=new trees.Node(11);
        trees.Node b=new trees.Node(1);
        root.left=a;
        root.right=b;
        trees.Node c=new trees.Node(9);
        trees.Node d=new trees.Node(5);
        a.left=c;
        a.right=d;
        trees.Node e=new trees.Node(8);
        b.right=e;
        bfs(root);
        delete(root,5);
    }

}

 */

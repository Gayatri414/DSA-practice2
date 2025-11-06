import java.util.*;
/*
public class trees {
    public static class  Node {
        int val;
        Node right;
        Node left;

        public Node(int val) {
            this.val = val;
        }
    }
        public static void display(Node root){
        if(root==null) return;
            System.out.println(root.val+"-> ");
          if(root.left!=null)  System.out.print(root.left.val+" ->");
            if(root.right!=null)  System.out.print(root.right.val);
            System.out.println();
            display(root.left);
            display(root.right);
        }
        public static void preorder(Node root){
        if(root==null) return;
        System.out.print(root.val+" ");
        preorder(root.left);
        preorder(root.right);
        }
        public static int size(Node root){
        if(root==null)return 0;
        return 1 + size(root.left) + size(root.right);
        }
         public static int sum(Node root){
        if(root==null)return 0;
        return root.val + sum(root.left) + sum(root.right);
        }
        public static int max(Node root){
        if(root==null)return Integer.MIN_VALUE;
        int a=root.val;
        int b=max(root.left);
        int c=max(root.right);
        return Math.max(a,Math.max(b,c));
        }
        public static int height(Node root){
        if(root==null)return 0;
        if(root.left==null&&root.right==null) return 0;
        return 1+Math.max(height(root.left),height(root.right));
        }
public static int min(Node root){
        if(root==null) return Integer.MAX_VALUE;
        return Math.min(root.val,Math.min(min(root.left),min(root.right)));
}
public static int product(Node root){
        if(root==null) return 1;
        if(root.right==null&&root.left==null) return 1;
        return root.val*product(root.left)*product(root.right);
}

    public static void main(String[] args) {
        Node root=new Node(10);
        Node a=new Node(11);
        Node b=new Node(1);
        root.left=a;
        root.right=b;
        Node c=new Node(9);
        Node d=new Node(5);
        a.left=c;
        a.right=d;
        Node e=new Node(8);
        b.right=e;
        display(root);
        System.out.println("preorder");
        preorder(root);
        System.out.println();
        System.out.println("size");
        System.out.println(  size(root));
        System.out.println("sum");
        System.out.println(sum(root));
        System.out.println("max");
        System.out.println(max(root));
        System.out.println("height");
        System.out.println(height(root));
        System.out.println("min");
        System.out.println( min(root));
        System.out.println("product");
        System.out.println(product(root));
    }
}
 */
/*
public class trees {
    public static class  Node {
        int val;
        Node right;
        Node left;

        public Node(int val) {
            this.val = val;
        }
    }
    public static void preorder(Node root){//root left right
        if(root==null) return;
            System.out.println(root.val);
        preorder(root.left);
        preorder(root.right);
    }
    public static void inorder(Node root) {//left right root
        if (root == null)
return;
            inorder(root.left);
        System.out.println(root.val);
        inorder(root.right);
    }
        public static void postorder(Node root){//left right root
        if(root==null) return ;

        postorder(root.left);
        postorder(root.right);
        System.out.println(root.val);

    }
//    public static void pip(int n){
//        if(n==0)return;
//        System.out.println("pre "+n);
//        pip(n-1);
//        System.out.println("in "+n);
//        pip(n-1);
//        System.out.println("post "+n);
//    }


    public static void main(String[] args) {

        Node root=new Node(10);
        Node a=new Node(11);
        Node b=new Node(1);
        root.left=a;
        root.right=b;
        Node c=new Node(9);
        Node d=new Node(5);
        a.left=c;
        a.right=d;
        Node e=new Node(8);
        b.right=e;
        System.out.println("pre" );
        preorder(root);
        System.out.println("in");
inorder(root);
        System.out.println("post");
postorder(root);
    }
}
 */
//bfs level order traversal
public class trees {
    public static class  Node {
        int val;
        Node right;
        Node left;

        public Node(int val) {
            this.val = val;
        }
    }
    public static int size(Node root){
        if(root==null)return 0;
        return 1 + size(root.left) + size(root.right);
    }
    public static void bfs(Node root){//iterative way no recursion
        Queue<Node> q=new LinkedList<>();
       if(root!=null) q.add(root);
        while(q.size()>0){
            Node temp=q.peek();

            if(temp.left!=null) q.add(temp.left);
            if(temp.right!=null) q.add(temp.right);
            System.out.println(temp.val+" ");
            q.remove();
        }
    }
    public static void main(String[] args) {
        Node root=new Node(10);
        Node a=new Node(11);
        Node b=new Node(1);
        root.left=a;
        root.right=b;
        Node c=new Node(9);
        Node d=new Node(5);
        a.left=c;
        a.right=d;
        Node e=new Node(8);
        b.right=e;
       bfs(root);
    }
}











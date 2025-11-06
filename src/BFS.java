public class BFS {
    public static class  Node {
        int val;
        Node right;
        Node left;

        public Node(int val) {
            this.val = val;
        }
    }
    public static void nthLevel(Node root,int n){
        if(root==null)return;
        if(n==1) System.out.print(root.val+" ");
        nthLevel(root.left,n-1);
        nthLevel(root.right,n-1);
    }
    public static int height(Node root){
        if(root==null||root.left==null&&root.right==null) return 0;
        return 1+ Math.max(height(root.left),height(root.right));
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
//        nthLevel(root,1);
//        nthLevel(root,2);
//        nthLevel(root,3);
//        nthLevel(root,4);
        int level=height(root)+1;
        for(int i=1;i<=level;i++){
            nthLevel(root,i);
            System.out.println();
        }
    }
}

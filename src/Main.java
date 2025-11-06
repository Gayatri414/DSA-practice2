import java.util.*;
//write a program to print the element of both the diagonal in a square matrix
/*

public class Main{
    public static void print(int[][]arr,int r,int c){

//                if(arr[i][i]==arr[j][j]){
//                    System.out.print(arr[i][j]+" ");
//                }
                System.out.print("Main Diagonal: ");
                for (int i = 0; i < r; i++) {
                    System.out.print(arr[i][i] + " ");
                }

                System.out.println();

                System.out.print("Secondary Diagonal: ");
                for (int i = 0; i < r; i++) {
                    System.out.print(arr[i][c - 1 - i] + " ");
                }
                System.out.println();
            }






    public static void main(String[] args) {
        int[][] arr={{ 1,1,2}
                ,{1,2,2}
                ,{1,2,3}
                };
        int r=arr.length;
        int c=arr[0].length;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
        print(arr,r,c);
    }
}

 */

//write a program to rotate the matrix by 90 degree anti clock wise
/*
public class Main {
    public static int[][] tranpose(int[][]arr,int r,int c){
        int[][]matrix=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                matrix[i][j]=arr[j][i];
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        return matrix;
    }
    public static void print(int[][]arr,int r,int c){
 int[][] t=tranpose(arr,r,c);
        System.out.println();

for(int i=0;i<r;i++) {
    for (int j = 0; j < c; j++) {
            int temp = t[0][j];
            t[0][j] = t[r - 1][j];
            t[r - 1][j] = temp;
            System.out.print(t[i][j] + " ");
        }
        System.out.println();

}

    }
    public static void main(String[] args) {
        int[][] arr={{ 1,2,3}
                ,{4,5,6}
                ,{7,8,9}
        };
        int r=arr.length;
        int c=arr[0].length;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
       // tranpose(arr,r,c);
      //  print(arr,r,c);
    }
}
 */
/*print the matrix in wave form input
1 2 3
4 5 6
6 7 5
o/p 741258963
 */
/*
public class Main {
    public static void array(int [][]arr,int r,int c){
        for(int j=0;j<c;j++){
            if(j%2==0){//even coloumn
            for(int i=r-1;i>=0;i--) {
                System.out.print(arr[i][j]);
            }
            }//oddf coloumn
            else{
                for(int i=0;i<r;i++) {
                    System.out.print(arr[i][j]);
                }
            }
        }
    }
    public static void main(String[] args) {
        int[][] arr={{ 1,2,3}
                ,{4,5,6}
                ,{7,8,9}
        };
        int r=arr.length;
        int c=arr[0].length;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        array(arr,r,c);
    }
}
 */
//given a positive integer n generated a n*n matrix in spiral order
import java.util.*;
/*
public class Main {
    public static void spiral(int[][] arr, int n) {
        int t = 0;       // top row
        int b = n - 1;   // bottom row
        int l = 0;       // left column
        int r = n - 1;   // right column
        int total = 0;

        while (total < n * n) {
            // 1. Top row (left → right)
            for (int i = l; i <= r && total < n * n; i++) {
                System.out.print(arr[t][i] + " ");
                total++;
            }
            t++;

            // 2. Right column (top → bottom)
            for (int i = t; i <= b && total < n * n; i++) {
                System.out.print(arr[i][r] + " ");
                total++;
            }
            r--;

            // 3. Bottom row (right → left)
            for (int i = r; i >= l && total < n * n; i--) {
                System.out.print(arr[b][i] + " ");
                total++;
            }
            b--;

            // 4. Left column (bottom → top)
            for (int i = b; i >= t && total < n * n; i--) {
                System.out.print(arr[i][l] + " ");
                total++;
            }
            l++;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[][] arr = new int[n][n];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println("Spiral Order:");
        spiral(arr, n);
    }
}
 */
// triangle by using recursion--bubble sort
/*
public class Main{
    static void triangle(int r,int c) {
        if (r == 0) {
            return;
        }
        if(c<r){
            System.out.print("*");
            triangle(r,c+1);
        }else{
            System.out.println();
            triangle(r-1,0);
        }
    }
    public static void main(String[] args) {
        triangle(4,0);
    }
}

 */
//p processed(empty), up unprocessed(original)
//removed a
/*
public class Main{
    static void skip(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch=up.charAt(0);
        if(ch=='a'){
            skip(p,up.substring(1));
        }else{
           skip(p+ch,up.substring(1));
        }
    }
    public static void main(String[] args) {
skip("","abbacd");
    }
}
 */
//skip apple
/*
public class Main {
    static String  skipApple(String up ){
        if(up.isEmpty()){
            return "";
        }
        if( up.startsWith("apple")){
            return skipApple(up.substring(5));
        }else{
           return up.charAt(0)+skipApple(up.substring(1));
        }
    }
    public static void main(String[] args) {
        System.out.println(skipApple("abaapplebnh"));
    }
}
 */
//subsequence
/*
public class Main{
    static void subseq(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch=up.charAt(0);
        subseq(p+ch,up.substring(1));
        subseq(p,up.substring(1));
    }
    public static void main(String[] args) {
subseq(" ","abc");
    }
}

 */
//ascii
/*public class Main{
    public static void main(String[] args) {
        char ch='a';
        System.out.println(ch+0);
    }
}

 */
//Ascii value substring
/*
public class Main{
    static void subseq(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch=up.charAt(0);
        subseq(p+(ch+0)+" ",up.substring(1));

        subseq(p,up.substring(1));
    }
    public static void main(String[] args) {
        subseq(" ","abc");
    }
}

 */
//subset
/*
public class Main{
    static List<List<Integer>> substet(int[] arr)

    {
      List<List<Integer>> outer  = new ArrayList<>();
        outer.add(new ArrayList<>());
        for(int num:arr){
            int n=outer.size();
            for(int i=0;i<n;i++){
                List<Integer> internal=new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
            }
        }
        return outer;
    }
    public static void main(String[] args) {
int[]arr={1,2,3,4,5,6};
List<List<Integer>> ans=substet(arr);
for(List<Integer> list:ans){
    System.out.println(list);
}
    }
}
*/

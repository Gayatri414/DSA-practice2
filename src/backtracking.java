import java.util.*;
//rat in maze--count the ways
/*
public class backtracking {
    static int count(int r,int c){
        if(r==1||c==1){
            return 1;
        }
        int left=count(r-1,c);
        int right=count(r,c-1);
        return left+right;
    }
    public static void main(String[] args) {
        System.out.println(count(3,3));
    }
}

 */
//print actual path
/*
public class backtracking {
    static void path(String p,int r,int c){
        if(r==1&&c==1){
            System.out.println(p);
            return;
        }
        if(r>1){
            path(p+'D',r-1,c);
        }
        if(c>1){
            path(p+'R',r,c-1);
        }
    }
    public static void main(String[] args) {
path(" ",3,3);
    }
}
*/
// Including Diagonal Paths
/*
public class backtracking {
    static void path(String p,int r,int c){

            if(r==1&&c==1){
                System.out.println(p);
                return;
            }
            if(r>1&&c>1){
                path(p+'v',r-1,c-1);
            }
            if(r>1){
                path(p+'D',r-1,c);
            }
            if(c>1){
                path(p+'R',r,c-1);
            }
        }

    public static void main(String[] args) {
        path(" ",3,3);
    }
}
 */
//maze with obstacle
/*
public class backtracking{
    static void path(String p,boolean[][] maze,int r,int c){

        if(r==maze.length-1&&c==maze[0].length-1){
            System.out.println(p);
            return;
        }if(!maze[r][c]){
            return;
        }
        //i am considering this block in my path
        maze[r][c]=false;

        if(r< maze.length-1){
            path(p+'D',maze,r+1,c);
        }
        if(c<maze[0].length-1){
            path(p+'R',maze,r,c+1);
        }
        //this line is where the function will be over
        //so before the function gets removed , also remove the chnges that were made by tthat function
        maze[r][c]=true;
    }

    public static void main(String[] args) {
boolean[][]board={
        {true,true,true},
        {true,false,true},
        {true,true,true}
};
path(" ",board,0,0);
    }
}

 */
//n queens
//public class backtracking{
//    static int queens (boolean[][] board,int row){
//        if(row==board.length){
//            display(board);
//            return 1;
//        }
////placing the queen
//        int count=0;
//        for(int col=0;col<board.length;col++){
//            //place the queen if is safe
//        }
//        return count;
//    }
//    private static void display(boolean[][]board){
//        for(boolean[]row:board){
//            for(boolean element:row){
//                if(element){
//                    System.out.println("Q ");
//                }else{
//                    System.out.println("x ");
//                }
//            }
//            System.out.println();
//        }
//    }
//    public static void main(String[] args) {
//
//    }
//}
//
//
import java.util.*;

public class backtracking{

    // Function to print the board
    static void printBoard(char[][] board) {
        for (char[] row : board) {
            for (char c : row) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // Check if placing queen at (row, col) is safe
    static boolean isSafe(char[][] board, int row, int col, int n) {
        // check column above
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }

        // check upper-left diagonal
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }

        // check upper-right diagonal
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }

        return true;
    }

    // Backtracking function
    static void solve(char[][] board, int row, int n) {
        if (row == n) {
            printBoard(board);   // ✅ found a solution
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col, n)) {
                board[row][col] = 'Q';       // choose
                solve(board, row + 1, n);    // explore
                board[row][col] = '.';       // un-choose (backtrack)
            }
        }
    }

    public static void main(String[] args) {
        int n = 4;   // try 4 queens
        char[][] board = new char[n][n];

        // initialize empty board
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }

        solve(board, 0, n);
    }
}

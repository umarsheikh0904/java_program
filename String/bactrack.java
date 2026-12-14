import java.util.*;
public class bactrack {
    public static void main(String[] args) {
        List<List<String>> list = new ArrayList<>();
        int n=4;
        boolean[][] board = new boolean[n][n];
        
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }

        nqueen(0,board);
        return;
    
    }

    static void nqueen(int row, boolean[][] board){

        if(row==board.length){
            dispaly(board);
            return;
        }

        for(int col=0;col<board.length;col++){
            if(isSafe(row, col,board))
            board[row][col]=false;
            nqueen(row+1, board);
            board[row][col]=false;
        }
    }

    static boolean isSafe(int row,int col,boolean[][] board){
         //col check----
         for(int i=0;i<row;i++){
            if(board[i][col]) return false;
         }

         for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(board[i][j]) return false;
         }

         for(int i=row-1,j=col+1;i>=0 && j<board.length;i--,j++){
            if(board[i][j]) return false;
         }
    }

    static void dispaly(boolean[][] board){

    }
}

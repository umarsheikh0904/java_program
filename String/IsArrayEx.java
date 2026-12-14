import java.util.*;
public class IsArrayEx {
public static void helper(int[] arr,int r,int c)
{

}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    //int m=sc.nextInt();
   // int n=sc.nextInt();
    int[][] arr=new int[3][3];
    for(int row=0;row<arr.length;row++ ){
        for(int col=0;col<arr[row].length;col++){
            arr[row][col]=sc.nextInt();
           }
    }
    for(int row=0;row<arr.length;row++ ){
        for(int col=0;col<arr[row].length;col++){
            System.out.print(arr[row][col]+" ");
           }
           System.out.println();
    }

}
}

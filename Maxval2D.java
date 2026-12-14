import java.util.*;
public class Maxval2D{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
        int[][] arr=new int[3][3];
         System.out.println("enter the element of array");
        for(int r=0;r<arr.length;r++){
            for(int c=0;c<arr[r].length;c++){
                arr[r][c]=sc.nextInt();
            }
        }
      int ans= max(arr);
      System.out.println(ans);
    }
    public static int max(int[][] arr){
        int maxval=Integer.MIN_VALUE;
        for(int r=0;r<arr.length;r++){
            for(int c=0;c<arr[r].length;c++){
                if(arr[r][c]>maxval){
                    maxval=arr[r][c];
                }
            }
        }
        return maxval;

    }
}
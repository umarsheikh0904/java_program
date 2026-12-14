import java.util.*;
public class Searchin2D{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the value of target");
    int target=sc.nextInt();
        int[][] arr=new int[3][3];
         System.out.println("enter the element of array");
        for(int r=0;r<arr.length;r++){
            for(int c=0;c<arr[r].length;c++){
                arr[r][c]=sc.nextInt();
            }
        }
      int[] ans= search(arr,target);
      System.out.println(Arrays.toString(ans));
    }
    public static int[] search(int[][] arr,int target){
        for(int r=0;r<arr.length;r++){
            for(int c=0;c<arr[r].length;c++){
                if(arr[r][c]==target){
                    return new int[] {r,c};
                }
            }
        }
        return new int[] {-1,-1};

    }
}
import java.util.*;
public class BasicImp{
    public static void main(String[] args) {
    int[] arr={1,2,3,4,5,6};  
    helper(arr);  
  //  System.out.println(Arrays.toString(arr));
    }
    public static void helper(int[] arr){
    System.out.println(Arrays.toString(arr));
    int sum=arr[1]+arr[2];
    System.out.println(sum);
    }
}
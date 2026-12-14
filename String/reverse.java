import java.util.*;
public class reverse {
    public static int helper(int[] arr){
        int s=0;
        int e=arr.length-1;
        while(s<=e){
            int temp=arr[s];
            arr[s]=arr[e];
            arr[e]=temp;
            s++;
            e--;
        }
        return arr[0];
    }
    public static void main(String[] args){
        int[] arr={9,8,7,6,5,4,3,2,1};
        int result=helper(arr);
        System.out.println(result);

    }
}

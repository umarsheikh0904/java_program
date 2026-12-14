import java.util.*;
public class maxelementofArray {
    static int helper(int arr[],int idx){
        if(arr[idx]==arr.length-1){
            return  arr[idx];
        }
        int smallans=helper(arr,idx+1);
        return Math.max(arr[idx],smallans);
    }
   public static void main(String[] args) {
    int[] arr={1,2,3,7,4,5};
   /*  Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] arr=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }*/
    System.out.println(helper(arr,0));
   } 
}

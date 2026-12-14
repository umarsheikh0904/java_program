import java.util.*;
public class LS {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int target=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("search is found at index is:"+search(arr,target,0,n-1));
    }
   public static int search(int[] arr,int target,int index,int n){
       if(index==n){
        return -1;
       }
       if(arr[index]==target){
        return index;
       }
        return search(arr,target,index+1,n);
       
       
    }
    
}

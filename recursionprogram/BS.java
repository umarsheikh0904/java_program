import java.util.*;
public class BS {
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
   public static int search(int[] arr,int target,int s,int e){
       if(s>e){
        return -1;a
       }
       int m=s+(e-s)/2;
       if(arr[m]==target){
        return m;
       }
       if(arr[m]<target){
        return search(arr,target,m+1,e);
       }
         return search(arr,target,s,m-1);
    }
    
}

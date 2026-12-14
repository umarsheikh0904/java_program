import java.util.*;
public class SolutionLargest{
    public static int LargestNumber(int arr[],int n){
        int i;
        for( i=0;i<=n;i++){
            int j;
            for(j=i+1;i<n;j++){
                if (arr[i]>arr[i+1]){
                    int temp=arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=temp;
                } 
            }
        }
         System.out.println(arr[n]);
        return arr[n];
    } 
    public static void main(String[] args){
        int n=5;
        int arr[]={3,2,1,5,2};
        int largest=LargestNumber(arr,n);
        System.out.println("largest number is:"+largest);
    }
}
       
       // Sys
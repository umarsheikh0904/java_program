import java.util.*;
public class MaxSubArray{
    public static void maxsubarray(int arr[]){ 
        int currSum=0;
        int maxvalue=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){ 
            int start=i;
            for(int j=i;j<arr.length;j++){
                int end=j;
                currSum=0;
                for(int k=start;k<=end;k++){
                currSum+=arr[k];
                }
                System.out.println(currSum);
                if(maxvalue<currSum){
                    maxvalue=currSum;
                }
            }
            
        }
        System.out.println(" max sum is "+maxvalue);
    }
    public static void main(String[] args){
        int arr[]={2,4,6,8,10};
         maxsubarray(arr);
    }
}
import java.util.*;
public class SelectionSort
{
 public static void selectionsort(int[] arr){
    for(int i=0;i<arr.length-1;i++){
        for(int j=i+1;j>0;j--){
            if(arr[j]<arr[j-1]){
                int temp=arr[j-1];
                arr[j-1]=arr[j];
                arr[j]=temp;
            }
            else
            {
                break;
            }
        }
        
    }
  } 
  public static void main(String[] args){
   int[] arr={6,7,5,43,23,1,3};
   insertionsort(arr);
   System.out.println(Arrays.toString(arr));
 }
    
}

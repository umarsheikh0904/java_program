import java.util.*;
public class Selection{
    public static void selectionsort(int[] arr){
        for(int i=0;i<=arr.length-2;i++){
           int minIn=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[minIn]){
                    minIn=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[minIn];
            arr[minIn]=temp;
        }  
    }
    public static void main(String[] args){
    int[] arr={13,46,24,52,20,9};
     selectionsort(arr);
     for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
     }
}
}
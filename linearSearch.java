import java.util.*;
public class linearSearch{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the target");
        int target=sc.nextInt();
        System.out.println("enter the size of array");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter the element of array");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
      int ans=Search(arr,target);
      System.out.println(ans);
      int ans1=Search1(arr,target);
      System.out.println(ans1);
      boolean ans2=Search2(arr,target);
      System.out.println(ans2);


    }
    public static int Search(int arr[],int target){
        if(arr.length==0){
            return -1;
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
     public static int Search1(int arr[],int target){
        if(arr.length==0){
            return -1;
        }
        for(int element:arr){
            if(element==target){
                return element;
            }
        }
        return -1;
    }
    public static boolean Search2(int arr[],int target){
        if(arr.length==0){
            return false;
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return true;
            }
        }
        return false;
    }
}
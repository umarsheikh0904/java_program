public class BinarySearch{
    public static int binarySearch(int[] arr, int target){
        int s=0;
        int e=arr.length-1;
        while(s<=e){
            int mid=s+(e-s)/2;
        if(arr[mid]<target){
            s=mid+1;   
        }
        else if(arr[mid]>target){
            e=mid-1;
        }
        else{
            return mid;
        }
     }
     return -1;
    } 
    public static void main(String[] args){
        int[] arr={2,4,5,6,67,87,90,112,234,456,567};
        int target=112;
        int ans=binarySearch(arr,target);
        System.out.println("the element found at index :"+ans);
    }
}
import java.util.*;
public class  Test{
    public static boolean binarysearch(int[][] arr,int target){
        int s=0;
        int e=arr.length*arr[0].length-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            int m=arr[0].length;
            int r=mid/m;
            int c=mid%m;
            if(arr[r][c]==target){
                return true;
            }
            else if(arr[r][c]<target){
                s=mid+1;
            }
            else{
                e=mid-1;
            }
        }
        return false;
    }
    public static void main(String[] args){
        int[][] arr={
            {3,4,6,8},
            {10,12,13,15},
            {17,18,19,20}
        };
        int target=13;
        boolean ans=binarysearch(arr,target);
        System.out.println(ans);
    }

}
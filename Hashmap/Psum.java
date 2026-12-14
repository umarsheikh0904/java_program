import java.util.*;
public class Psum{
    public static int helper(int[] arr,int l,int r){
      int[] preSum=new int[arr.length];
      preSum[0]=0;
      for(int i=1;i<preSum.length;i++){
        preSum[i]=preSum[i-1]+arr[i-1];
      }
      int ans=preSum[r-1]-preSum[l-1];
      return ans;
    }

    public static void main(String[] args){
      int[] arr={1,2,3,4,5};
      int l=2;
      int r=4;
      int result=helper(arr,l,r);
      System.out.println(result);
    }
}


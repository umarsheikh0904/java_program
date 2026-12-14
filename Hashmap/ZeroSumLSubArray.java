import java.util.HashMap;
import java.util.*;
public class ZeroSumLSubArray {
   static int ismaxLen(int[] a,int n){
    HashMap<Integer,Integer> mp=new HashMap<>();
    int preSum=0;int MaxLen=0;
    mp.put(0,-1);
    for(int i=0;i<a.length;i++){
        preSum+=a[i];
        if(mp.containsKey(preSum)){
            MaxLen=Math.max(MaxLen,i-mp.get(preSum));
        }
        else{
            mp.put(preSum,i);
        }
    }
    return MaxLen;
   } 
   public static void main(String[] args) {
    int[] a={15,-2,2,-8,1,7,10,-23};
   int ans= ismaxLen(a, 8);
   System.out.println(ans);
   }
}

import java.util.*;
public class TrappedWater{
    public static int trappedwater(int heigth[]){
        int n=heigth.length;
        int leftMax[]=new int[n];
        leftMax[0]=heigth[0];
        for(int i=1;i<heigth.length;i++){
            leftMax[i]=Math.max(heigth[i],leftMax[i-1]);
        }
        int rightMax[]=new int[n];
        rightMax[n-1]=heigth[n-1];
        for(int i=n-2;i>=0;i--){
            rightMax[i]=Math.max(heigth[i],rightMax[i+1]);
        }
        int trappedwt=0;
        for(int i=0;i<n;i++){
            int waterlevel=Math.min(leftMax[i],rightMax[i]);
            trappedwt+=waterlevel-heigth[i];
        }
        return trappedwt;
    }
    public static void main(String[] args){
        int heigth[]={4,2,0,6,3,2,5};
       int tp= trappedwater(heigth);
       System.out.println("trapped water is "+tp);
        
    }
}
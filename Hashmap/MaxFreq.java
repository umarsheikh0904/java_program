import java.util.*;
public class MaxFreq {
  public static void main(String[] args) {
    int[] arr={1,2,2,3,4,5,6,72,4,5,55,5,2,2,2,4,5,6,7,8};
    HashMap<Integer,Integer> freq=new HashMap<>();
    for(int el:arr){
        if(!freq.containsKey(el)){
            freq.put(el,1);
        }
        else{
            freq.put(el,freq.get(el)+1);
        }
    }
    System.out.println("frequency Map");
    System.out.println(freq.entrySet());
    int mxFreq=0;int KeyAns=-1;
    for(var e:freq.entrySet()){
        if(e.getValue()>mxFreq){
            mxFreq=e.getValue();
            KeyAns=e.getKey();
        }
    }
    System.out.printf("%d has maximum frequeny and it occur %d times",KeyAns,mxFreq);
  }  
}

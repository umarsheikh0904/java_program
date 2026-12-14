import java.util.*;
public class longestconsecutive {
  public static int helper(int[] nums)  {
    HashSet<Integer> st=new HashSet<>();
    for(int num:nums) st.add(num);
    int maxlen=0;
    for(int num:st){
        if(!st.contains(num-1)){
          int currNum=num;
          int currStreak=1;  
        while(st.contains(currNum+1)){
            currNum++;
            currStreak++;
        }
        maxlen=Math.max(maxlen,currStreak);
     } 
    }
    return maxlen;
  }
  public static void main(String[] args) {
    int[] nums={100,4,200,1,3,2};
    System.out.println(helper(nums));
  }
}

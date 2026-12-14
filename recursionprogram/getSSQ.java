import java.util.*;
public class getSSQ {
   static ArrayList<String> helper(String s){
    ArrayList<String> ans=new ArrayList<>();
    // base case
     if(s.length()==0){
        ans.add("");
        return ans;
     }
     char curr=s.charAt(0);
    ArrayList<String> smallans=helper(s.substring(1));
     for(String ss:smallans){
        ans.add(ss);
        ans.add(curr+ss);
     }
      return ans;
   }
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    ArrayList<String> ans=helper(s);
    for(String ss:ans){
        System.out.println(ss);
    }
   }
}

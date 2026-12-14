import java.util.*;
public class printSSQ {
   static void helper(String s,String currAns){
    
    // base case
     if(s.length()==0){
        System.out.println(currAns);
        return ;
     }
     char curr=s.charAt(0);
     String remstring=s.substring(1);
     helper(remstring,currAns+curr);
     helper(remstring,currAns);
   }
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    helper(s,"");
   }
}

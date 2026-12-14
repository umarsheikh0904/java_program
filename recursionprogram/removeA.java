import java.util.*;
public class removeA {
    public static String helper(String s,int idx){
          if(idx==s.length()) return " ";
          String smallans=helper(s,idx+1);
          char currChar=s.charAt(idx);
          if(currChar!='a'){
            return currChar+smallans;
          }
          else{
            return smallans;
          }
    }
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      String s=sc.nextLine();  
      System.out.println(helper(s,0));

    }
}

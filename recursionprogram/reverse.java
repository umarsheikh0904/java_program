import java.util.*;
public class reverse {
    public static String helper(String s){
      if(s.length()==0) return "";
      String smallans=helper(s.substring(1));
      char CurrChar=s.charAt(0);
      String result=smallans+CurrChar;
      return result;
    }
     public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      String s=sc.nextLine();  
      System.out.println(helper(s));

    }
}


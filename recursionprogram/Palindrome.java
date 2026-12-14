import java.util.*;
public class Palindrome {
    public static String helper(String s,int idx){
      if(idx==s.length()) return "";
      String smallans=helper(s,idx+1);
      char CurrChar=s.charAt(idx);
      String result=smallans+CurrChar;
      return result;
    }
     public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      String s=sc.nextLine();  
      String rev=helper(s,0);
      if(rev.equals(s)){
        System.out.printf("%s is a Palindrome",s);
      }
      else{
        System.out.printf("%s is Not Palindrome",s);
      }

    }
}


import java.util.*;
public class palindrome1 {
    public static boolean helper(String s,int l,int r){
        

      if(l>=r) return true;
      return (s.charAt(l)==s.charAt(r)&&helper(s,l+1,r-1));

    }
     public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      String s=sc.nextLine();  
      int l=0;
      int r=s.length()-1;
      System.out.println( helper(s,l,r));
      

    }
}


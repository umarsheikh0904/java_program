public class IsEvenOdd {
    public static void main(String[] args){
        int n=68;
      System.out.println(helper(n));
    }
    public static boolean helper(int n){
      return(n&1)==1;
    }
}

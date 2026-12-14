import java.util.*;
public class Factmemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long[] dp=new long[1000];
        System.out.println(fact(n,dp));
    
    }
    public static long fact(long n,long[] dp){ 
    if(n==0 || n==1){
        return 1;
    }
    if(dp[(int)n] != 0) return dp[(int) n];
     dp[(int)n]=n*fact(n-1,dp);
     return dp[(int)n];
}
    
}

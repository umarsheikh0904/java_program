public class Sum{
    public static int helper(int n){
if(n==0){
    return 0;
}
int dig=n%10;
int sum=helper(n/10);
return sum +dig;

    } public static void main(String[] args){
        int n=583;
      int sum=helper(n);
      System.out.println(sum);
    }
}
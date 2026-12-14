public class seriesSum {
    public static int helper(int n){
        if(n==0) return 0;
        if(n%2==0){
            return helper(n-1)-n;
        }
        else{
            return helper(n-1)+n;        }
    }
    public static void main(String[] args) {
        int n=4;
        System.out.println(helper(n));
    }
    
}

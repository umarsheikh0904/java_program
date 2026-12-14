public class Arms1 {
    public static int countdigit(int n){
        int c=0;
        if(n==0) return n;
        c=1+countdigit(n/10);
         return c;
        
    }
    public static int Armstrong(int n){
        int c=countdigit(n);
        int arm=0;
        int rem=n%10;
        int ans=Math.pow(rem,c);
        if(n>10){
            Armstrong(n/10);
        }
         return ans;
        
    }
    public static void main(String[] args) {
        int n=45346;
        System.out.println(countdigit(n));
    }
}

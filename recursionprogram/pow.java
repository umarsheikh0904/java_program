public class pow {
    public static int helper(int p,int q){
        if(q==0){
            return 1;
        }
          int ans=  helper(p,q/2);
          if(q%2==0){
                    return ans*ans;
           }
           else{
            return p*ans*ans;
           }
    }
    public static void main(String[] args) {
        int p=2;
        int q=4;
      int result=  helper(p,q);
      System.out.println(result);
    }
}

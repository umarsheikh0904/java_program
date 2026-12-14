public class countdigit{
    public static int helper(int n){
        int d=n%10;
        int count=helper(n/10);
        if(d==1){
            return count+1;
        }
        else{
            return count;
        }


    }
    public static void main(String[] args){
        int n=100115;
      int count= helper(n);
      System.out.println(count);
    }
}
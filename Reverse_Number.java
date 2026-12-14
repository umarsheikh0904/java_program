public class Reverse_Number{
    public static void main(String[] args){
        int n=10899;
        int r;
        int rev=0;
        while(n>0){
            r=n%10;
            rev=rev*10+r;
            n=n/10;
             }
             System.out.print("Reverse Number is:"+rev);
    }
} 
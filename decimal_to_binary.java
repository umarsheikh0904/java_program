import java.util.*;
public class decimal_to_binary{
    public static void dectobin(int n){
        int MyNum=n;
        int i=0;
        int binary=0;
        while(n>0){
            int rem=n%2;
            binary=binary+rem*(int)Math.pow(10,i);
            i++;
            n=n/2;
        }
        System.out.println("the binary number of "+ MyNum +" = "+binary);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the decimal number: ");
        int n=sc.nextInt();
        dectobin(n);
    }
}
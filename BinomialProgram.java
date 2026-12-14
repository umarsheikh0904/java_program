import java.util.*;
public class BinomialProgram{
    public static int factorial(int n){
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        return fact;
    }
    public static int BinomialCoeff(int n,int r){
        int fact_n=factorial(n);
        int fact_r=factorial(r);
        int fact_nmr=factorial(n-r);
        int BC=fact_n/(fact_r*fact_nmr);
        return BC;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the n: ");
        int n=sc.nextInt();
        System.out.print("enter the r :");
        int r=sc.nextInt();
        System.out.print(BinomialCoeff(n,r));
    }
}
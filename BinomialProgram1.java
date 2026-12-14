import java.util.*;
public class BinomialProgram1{
    public static int factorial(int n,int r){
        int fact_n=1;
        for(int i=1;i<=n;i++){
            fact_n=fact_n*i;
        }
        return fact_n;
        int fact_r=1;
        for(int i=1;i<=r;i++){
            fact_r=fact_r*i;
        }
        return fact_r;
        int fact_nmr=1;
        for(int i=1;i<=n-r;i++){
            fact_nmr=fact_nmr*i;
        }
        return fact_nmr;
        int BC=fact_n/(fact_r*fact_nmr);
        System.out.print("factorial is : "+BC);
    }
    //public static int BinomialCoeff(int n,int r){
      //  int fact_n=factorial(n);
      //  int fact_r=factorial(r);
      //  int fact_nmr=factorial(n-r);
      //  int BC=fact_n/(fact_r*fact_nmr);
      //  return BC;
    //}
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the n: ");
        int n=sc.nextInt();
        System.out.print("enter the r :");
        int r=sc.nextInt();
       // System.out.print(BinomialCoeff(n,r));
       factorial(n,r);
    }
}
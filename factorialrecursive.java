import java.util.Scanner;
public class factorialrecursive{
    public static int calculatefactorial(int n){
        if(n==0||n==1)
    {
        return 1;
    }
    else{
        return n*calculatefactorial(n-1);
    }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the input");
        int n=sc.nextInt();
        int fact=calculatefactorial(n);
        System.out.println("factorial is" +  fact);
    }

}
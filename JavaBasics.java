import java.util.Scanner;
public class JavaBasics{
    public static void sum(){
        Scanner in = new Scanner(System.in);
    System.out.println("enter the first num1:");
    int num1=in.nextInt();
    System.out.println("enter the first num2:");
    int num2=in.nextInt();
    int sum1=num1+num2;
    System.out.println("sum is:"+sum1);
    }
    public static void main(String args[]){
        sum();
    }
      
}
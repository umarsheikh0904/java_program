import java.util.Scanner;

public class Arm {
    public static int countdigit(int n){
        int count=0;
        while(n>0){
            n=n/10;
            count++;
        } 
       return count;
    }
    public static void helper(int n){
        int m=n;
        int count=countdigit(n);
        int arm=0;
        while(n>0){
            int rem=n%10;
            arm+=Math.pow(rem,count);
            n=n/10;
        }
        if(m==arm){
            System.out.println("this number is armstrong number");
        }else{
        System.out.println("Not");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
       helper(n);
    }
}

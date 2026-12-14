import java.util.*;
public class BinarytoDecimal{
    public static void BintoDec(int BinNum){
        int MyNum=BinNum;
        int i=0;
        int decNum=0;
        while(BinNum>0){
            int lastdigit=BinNum%10;
            decNum=decNum+lastdigit*(int)Math.pow(2,i);
            i++;
            BinNum=BinNum/10;
        }
        System.out.println("decimal of"+ MyNum +" = " +decNum);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the binary number");
        int BinNum=sc.nextInt();
        BintoDec(BinNum);
    }

}
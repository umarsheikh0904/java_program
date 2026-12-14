import java.util.*;
public class evendigit{
    public static void main(String[] args){
        int[] arr={12,345,2,6,1768,98};
        int c=0;
        for(int num:arr){
            int vr=getdigitscount(num);
            if(vr%2==0){
                c++;
            }
        }
    System.out.println("Count of numbers with even digits: " + c);
  

    }
    public static int getdigitscount(int arr){
        int c=0;
        while(arr>0){
            c++;
            arr=arr/10;
        }
    
    return c;
      
    }
}
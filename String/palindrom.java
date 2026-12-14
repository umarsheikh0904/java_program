import java.util.*;
public class palindrom {
    public static boolean helper(String str){
        for(int i=0;i<=str.length()/2;i++){
            char s=str.charAt(i);
            char e=str.charAt(str.length()-1-i);
            if(s!=e){
                return false;
            }
        }
        return true;  
    }
    public static void main(String[] args){
        String str="abcdca";
        boolean z;
       z= helper(str);
       System.out.println(z);

    }
}

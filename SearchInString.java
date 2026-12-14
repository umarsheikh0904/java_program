import java.util.*;
public class SearchInString{
    public static void main(String[] args){
        String name="umarsheikh";
        char target='l';
       boolean ans=Search(name,target);
       System.out.println(ans);

       System.out.println(Arrays.toString(name.toCharArray()));
    }
    public static boolean Search(String name,char target){
        if(name.length()==0){
            return false;
        }
        for(int i=0;i<name.length();i++){
            if(target==name.charAt(i)){
                return true;
            }
        }
        return false;

    }
    public static boolean Search2(String name,char target){
        if(name.length()==0){
            return false;
        }
        for(char ch:name.toCharArray()){
            if(target==ch){
                return true;
            }
        }
        return false;

    }
}
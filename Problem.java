import java.util.ArrayList;
import java.util.Collections;
public class Problem{
    public static void ReverseArray(ArrayList<Integer>list){
     int i=0;
     int j=list.size()-1;
     while(i<j){
        int temp=Integer.valueOf(list.get(i));
        list.set(i,list.get(j));
        list.set(j,temp);
        i++;
        j--;
     }
     System.out.println("after reverse "+list);
    }
    public static void main(String[] args){
        ArrayList<Integer> list=new ArrayList<>(10);
           list.add(12);
           list.add(1);
           list.add(98);
           list.add(72); 
           list.add(82);
           list.add(32);

            
        System.out.println("Before reverse "+list);
        ReverseArray(list);
        Collections.sort(list);
        System.out.println("sort array "+list);
    }
}
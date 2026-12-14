import java.util.*;
public class BasicSet{
    public static void main(String[] args){
        HashSet<String> st=new HashSet<>();
        st.add("James");
        st.add("Scott");
        st.add("Rony");
        st.add("James");
        System.out.println(st.contains("James"));
        System.out.println(st);
        System.out.println(st.size());
        st.remove("James");
        System.out.println(st.contains("James"));
        System.out.println(st.size());
        st.add("Marks");
        for(String s:st){
            System.out.println(s);
        }
    }
}
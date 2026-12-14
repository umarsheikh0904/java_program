import java.util.Stack;
public class copystinsameord {
    public static void main(String[] args) {
    Stack<Integer> st=new Stack<>();
    st.push(1);
    st.push(2);
    st.push(3);
    st.push(4);
    st.push(5);
    Stack<Integer>mt=new Stack<>();
     while(st.size()>0){
        mt.push(st.pop());
     }
     Stack<Integer> lt=new Stack<>();
     while(mt.size()>0){
        lt.push(mt.pop());
     }
     System.out.println(lt);
 }
}

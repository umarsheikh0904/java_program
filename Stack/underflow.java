import java.util.Stack;
public class underflow {
    public static void main(String[] args){
    Stack<Integer> st=new Stack<>();
    st.push(1);
    st.push(2);
    System.out.println(st);
    st.pop();
    System.out.println(st);
    st.pop();
    System.out.println(st);
    st.pop(); // here occur empty stack exception;
 }
}

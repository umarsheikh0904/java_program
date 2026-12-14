import java.util.Stack;
public class basicstack {
    public static void main(String[] args) {
        
   Stack<Integer> st=new Stack<>();
    //push() function used adding element;
     st.push(1);
     st.push(23);
     st.push(90);
     st.push(5);  
      st.push(88);
      st.push(99);
      st.push(98);
     //peek() function used for getting top most element in the Stack.
     System.out.println(st.peek());
     System.out.println(st);
     st.pop();
     System.out.println(st);
     st.pop();
     System.out.println(st);
     System.out.println("size is "+st.size());
     while(st.size()>3){
        st.pop();
     }
 System.out.println(st);
 }
}
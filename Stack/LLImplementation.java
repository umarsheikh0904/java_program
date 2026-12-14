import java.util.*;
public class LLImplementation {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    }
    public static class Stack{
        private Node head=null;
        private int size=0;

        void push(int x){
            Node temp=new Node(x);
            temp.next=head;
            head=temp;
            size++;
        }
        void displayrev(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.val+" ");
                temp=temp.next;
            }
            System.out.println();
        }
        void displayrec(Node h){
            if(h==null) return;
            displayrec(h.next);
            System.out.print(h.val+" ");
  
        }
        void display(){
            displayrec(head);
            System.out.println();
        }
        int size(){
            return size;
        }
        int pop(){
          if(head==null){
            System.out.println("Stack is empty");
            return -1;
          }
          int x=head.val;
          head=head.next;
          return x;
        }
        
        int peek(){
             if(head==null){
            System.out.println("Stack is empty");
            return -1;
          }
          return head.val;
        }

        boolean isEmpty(){
            if(head==null) return true;
            else return false;
        }
    }
   public static void main(String[] args) {
        Stack st=new Stack();
        st.push(4);
        st.display();
        st.push(5);
        st.display();
        st.push(2);
        st.display();
        st.push(1);
        st.display();
        st.push(9);
        st.display();
   }
}

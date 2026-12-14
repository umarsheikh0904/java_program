import java.util.*;
public class LinkedListImplementaionofCircularQueue {
 public static class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
 } 
 public static class QueueLL{
    Node head=null;
    Node tail=null;
    int size=0;
    public void add(int x){
     Node temp=new Node(x);
        if(size==0){
            head=tail=temp;
            tail.next=head;
        }
        else{
            tail.next=temp;
            tail=temp;
            tail.next=head;
        }
        size++;
    }
    public int remove() throws Exception{
        if(size==0){
            throw new Exception("queue is empty");
        }
        int x=head.val;
        if(size==1){
            head=tail=null;
        }else{
        head=head.next;
        tail.next=head;
        }
        size--;
        return x;
    }
    public int peek()throws Exception{
       if(size==0){
         throw new Exception("queue is empty");
        } 
        return head.val; 
    }
    public boolean isEmpty(){
        if(size==0) return true;
        else return false;
    }
    public void display(){
        if(size==0){
            System.out.println("queue is empty");
            return;
        }
        Node temp=head;
         do{
            System.out.print(temp.val+" ");
            temp=temp.next;
        }while(temp!=head);
        System.out.println();
    }
 }
 public static void main(String[] args) throws Exception {
    QueueLL q=new QueueLL();
q.display();
q.add(1);
q.add(2);
q.add(3);
q.add(4);
q.add(5);
q.display();
//q.remove();
//q.display();
System.out.println(q.peek());
System.out.println(q.size);
 }
}

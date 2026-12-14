
public class SinglyCLL{
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val=val;
        }
    } 
    public static void display(Node head){
         Node temp=head;
         while(temp.next!=head){
            System.out.print(temp.val+" ");
            temp=temp.next;
         }
    }
   public static void main(String[] args) {
         Node a=new Node(1);
         Node b=new Node(10);
         Node c=new Node(2);
         Node d=new Node(99);
         Node e=new Node(19);
         a.next=b;
         b.next=c;
         c.next=d;
         d.next=e;
         display(a);
   } 
}

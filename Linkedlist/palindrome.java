public class palindrome {
    public static class Node{
        int val;
        Node next;
        Node prev;
         Node(int val){
            this.val=val;
         }
    }
         public static boolean helper(Node head){
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            Node tail=temp;
            Node h=head;
            Node t=tail;
           
            while(h!=t){
                if(h.val!=t.val) return false;
                h=h.next;
                t=t.prev;
            }
            return true;
         }
         public static void main(String[] args) {
       Node a=new Node(1);
         Node b=new Node(2);
         Node c=new Node(3);
         Node d=new Node(2);
         Node e=new Node(1);
         a.prev=null;
         a.next=b;
         b.prev=a;
         b.next=c;
         c.prev=b;
         c.next=d;
         d.prev=c;
         d.next=e;
         e.prev=d;
         e.next=null;
        boolean ans= helper(a);
        System.out.println(ans);
      }
}

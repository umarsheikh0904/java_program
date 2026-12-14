public class doublyLL {
    public static class Node{
        int val;
        Node next;
        Node prev;
        Node(int val){
            this.val=val;
        }
    }
    public static Node insertAtHead(Node head,int x){
        Node t=new Node(x);
        t.next=head;
        head.prev=t;
        head=t;
        return head;
    }
    public static Node insertAtTail(Node head ,int x){ // when tail is not given;
       Node temp=head;
       while(temp.next!=null){
         temp=temp.next;
       }
       Node t=new Node(x);
       temp.next=t;
       t.prev=temp;
       temp=t;
       return head;
    }
    public static Node insertAtIdx(Node head,int idx,int x){
      Node temp=head;
      for(int i=1;i<=idx-1;i++){
        temp=temp.next;
      }
      Node s=temp.next;
      Node t=new Node(x);
      temp.next=t;
      t.prev=temp;
      t.next=s;
      s.prev=t;
      return head;
    }
    public static Node DeleteAtHead(Node head){
        head=head.next;
        head.prev=null;
        return head;
     //apply two case more one node and two node given
    }
    public static Node DeleteAtIdx(Node head,int idx){
        Node temp=head;
        for(int i=1;i<=idx-1;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        temp.next.prev=temp;
        return head;
    }
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void revdisplay(Node tail){
        Node temp=tail;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.prev;
        }
    }
     public static void randomdisplay(Node random){
        Node temp=random;
        while(temp.prev!=null){
            temp=temp.prev;
        }
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // 1 10 2 99 19
         Node a=new Node(1);
         Node b=new Node(10);
         Node c=new Node(2);
         Node d=new Node(99);
         Node e=new Node(19);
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
         //display(a);
         //revdisplay(e);
        // randomdisplay(c);
         //Node newNode=insertAtHead(a,30);
        // display(newNode);
        // Node newN=insertAtTail(a,66);
      //  display(newN);
     // insertAtIdx(a,3,68);
    // Node head=DeleteAtHead(a);
       // display(head);
        DeleteAtIdx(a,2);
        display(a);

    }
}

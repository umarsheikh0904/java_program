public class basicll {
    public static class Node{
     int data;  //value
     Node next; // address of next node
     Node(int data){
        this.data=data;
     }
    }
    public static void insertAtEnd1(Node head,int val){
            Node temp=new Node(val);
            Node t=head;
            while(t.next!=null){
                t=t.next;
            }
            t.next=temp;
         }
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static void displayr(Node head){
        if(head==null) return;
        System.out.print(head.data+" ");
        displayr(head.next);
    }
    public static void displayrev(Node head){
        if(head==null) return;
        displayrev(head.next);
        System.out.print(head.data+" ");
    }
    public static int length(Node head){
       int count=0;
       while(head!=null){
        count++;
        head=head.next;
       }
       return count;
    }
    public static void main(String[] args) {
        Node a=new Node(2);
        Node b=new Node(9);
        Node c=new Node(8);
        Node d=new Node(5);
        a.next=b;
        b.next=c;
        c.next=d;
      /*  System.out.println(a.data);
        System.out.println(a.next.data);
        System.out.println(a.next.next.data);
        System.out.println(a.next.next.next.data);
         */
       /*  Node temp=a;
        for(int i=1;i<=4;i++){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }*/
      /*  display(a);
       System.out.println();
       displayr(a);
       System.out.println();
       displayrev(a);
       System.out.println();
       int len=length(a);
       System.out.println(len);*/
       insertAtEnd1(a,23);
       display(a);
    }
}

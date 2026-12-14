public class TwoSum {
    public static class Node{
        int val;
        Node next;
        Node prev;
         Node(int val){
            this.val=val;
         }
    }
    public static void helper(Node head ,Node tail,int target){
        Node h=head;
        Node t=tail;
        boolean found=false;
        while(h.val<t.val){
            if(h.val+t.val==target){
                System.out.println("target is found"); 
                found=true;
                break;
            }
            if(h.val+t.val>target){
                t=t.prev;
            }
            else{
              h=h.next;  
            }
        }
        if(!found){
        System.out.println("Target is not found");
        }
    }
    public static void main(String[] args) {
       Node a=new Node(3);
         Node b=new Node(5);
         Node c=new Node(8);
         Node d=new Node(13);
         Node e=new Node(100);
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
         helper(a,e,16);
    }
}

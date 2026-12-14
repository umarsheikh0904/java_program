public class implementation {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
     
    public static class linkedlist{
        Node head=null;
        Node tail=null;
        int size=0;
         void insertAtEnd(int val){
            Node temp=new Node(val);
            if(head==null){
                head=temp;
                tail=temp;
            }
            else{
                tail.next=temp;
                tail=temp;
            }
            size++;
        }
         void insertAtHead(int val){
            Node temp=new Node(val);
            if(head==null){
                head=tail=temp;
            } else{
                temp.next=head;
                head=temp;
            }
            size++;
         }
         void insertAt(int idx,int val){
            Node t=new Node(val);
            Node temp=head;
            if(idx==size){
                insertAtEnd(val);
                return;
            }
            if(idx==0){
                insertAtHead(val);
                return;
            }
            for(int i=1;i<=idx-1;i++){
                temp=temp.next;
            }
             t.next=temp.next;
             temp.next=t;
             size++;
         }
         int getAt(int idx){
            Node temp=head;
            for(int i=1;i<=idx;i++){
                temp=temp.next;
            }
            return temp.data;
         }
         void deleteAt(int idx){
            if(idx==0){
                head=head.next;
                size--;
                return;
            }
            Node temp=head;
            for(int i=1;i<=idx-1;i++){
                temp=temp.next;
            }
            temp.next=temp.next.next;
            tail=temp;
            size--;
         }
         /*int size(){
            int count =0;
            Node temp=head;
            while(temp!=null){
                count++;
                temp=temp.next;
            }
            return count;
         }*/
         void display(){
           Node temp=head;
           while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
           }
           System.out.println();
    } 

    }
  public static void main(String[] args){
    linkedlist ll=new linkedlist();
    ll.insertAtEnd(3);
    // ll.display();
    ll.insertAtEnd(4);
   // ll.display();
    ll.insertAtEnd(9);
   // ll.display();
    ll.insertAtHead(7);
    //ll.display();
    ll.insertAt(4,10);
    ll.display();
    System.out.println(ll.getAt(3));
    ll.deleteAt(3);
    ll.display();
  }  
}

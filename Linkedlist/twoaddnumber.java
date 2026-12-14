 /**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    ListNode prev1=null;
    ListNode curr=l1;
    while(curr!=null){
      ListNode next=curr.next;
      curr.next=prev1;
      prev1=curr;
      curr=next;
    }
     ListNode prev2=null;
    ListNode curr2=l2;
    while(curr2!=null){
      ListNode next=curr2.next;
      curr2.next=prev2;
      prev2=curr2;
      curr2=next;
    }
    ListNode temp1=prev1;
    ListNode temp2=prev2;
    long s1=0;
    long s2=0;
    while(temp1!=null){
        s1=s1*10+temp1.val;
        temp1=temp1.next;
    }  
    while(temp2!=null){
        s2=s2*10+temp2.val;
        temp2=temp2.next;
    }
    ListNode b=new ListNode(); 
    if(s1==0&&s2==0){
        return b;
    }
    long s3=s2+s1;
    ListNode head=null;
    ListNode tail=null;
    while(s3>0){
        int rem=(int)(s3%10);
        ListNode temp=new ListNode(rem);
        if(head==null){
                head=temp;
                tail=temp;
            }
            else{
                tail.next=temp;
                tail=temp;
            }
        s3=s3/10;
    }
    return head;
  } 
}

 

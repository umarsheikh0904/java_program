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
    int c1=0;
    int c2=0;
    while(temp1!=null){
        c1++;
        temp1=temp1.next;
    }
    while(temp2!=null){
        c2++;
        temp2=temp2.next;
    }
    int maxlen=Math.max(c1,c2);
    temp1=prev1;
    temp2=prev2;
    while(max.len>0){
        int ans=temp1.val+temp2.val;
        temp1=temp1.next;
        temp2=temp2.next;
        maxlen--;
         ListNode temp=new ListNode(ans);
        if(head==null){
                head=temp;
                tail=temp;
            }
            else{
                tail.next=temp;
                tail=temp;
            }
    }
    ListNode prev3=null;
    ListNode curr3=head;
    while(curr3!=null){
      ListNode next=curr3.next;
      curr3.next=prev3;
      prev3=curr3;
      curr3=next;
    }
    return prev3
    }
}









    
 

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


        int sum = 0 ;
        int carry = 0 ;
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        while(l1!= null|| l2!=null )
        {
          int val1 = (l1 != null) ? l1.val : 0;
          int val2 = (l2 != null) ? l2.val : 0;
           sum = val1 + val2 + carry ;
          int digit = sum % 10;
          carry = sum / 10;
          if(l1 != null) l1 = l1.next;
          if(l2 != null) l2 = l2.next;
          ListNode newNode = new ListNode(digit);
          current.next = newNode;
          current = current.next; 
        }
        if(carry != 0)
        {
            ListNode newNode = new ListNode(carry);
            current.next = newNode ;
        }
        return dummy.next ;
    }
}
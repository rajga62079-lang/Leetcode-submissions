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
        ListNode ll1 = reverse(l1);
        ListNode ll2 = reverse(l2);
        ListNode t1 = ll1;
        ListNode t2 = ll2;
        int carry = 0;
        ListNode dummy = new ListNode(-1);
        ListNode d = dummy;
        while(t1 != null && t2 != null){

            int r = (t1.val + t2.val + carry) % 10;
            carry = (t1.val + t2.val+carry) / 10;
            
            ListNode result = new ListNode(r);
            d.next = result;
            d = d.next;
            t1 = t1.next;
            t2 = t2.next;
        }
        while(t1 != null){
            int r = (t1.val + carry) % 10;
            carry = (t1.val + carry) / 10;
            
            ListNode result = new ListNode(r);
            d.next = result;
            d = d.next;
            t1 = t1.next;
        }
        while(t2 != null){
            int r = (t2.val + carry) % 10;
            carry = (t2.val + carry) / 10;
            ListNode result = new ListNode(r);
            d.next = result;
            d = d.next;
            t2 = t2.next;
        }
        if(carry > 0){
            ListNode result = new ListNode(carry);
            d.next = result;
        }
        return reverse(dummy.next);
    }
    public static ListNode reverse(ListNode head){
        ListNode previous = null;
        ListNode forward = null;
        ListNode current = head;
        while(current != null){
            forward = current.next;
            current.next = previous;
            previous = current;
            current = forward;
        }
        return previous;
    }
}

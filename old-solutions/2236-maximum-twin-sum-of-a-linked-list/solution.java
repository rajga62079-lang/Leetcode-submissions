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
    public ListNode reverse(ListNode head){
        ListNode forward = null;
        ListNode previous = null;
        ListNode current = head;
        while(current != null){
            forward = current.next;
            current.next = previous;
            previous = current ;
            current = forward;
        }
        return previous;
    }
    public int pairSum(ListNode head) {
        if(head.next.next == null) return head.val + head.next.val;
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null && fast.next.next != null ){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode head2 = slow.next;
        slow.next = null;
        head2 = reverse(head2);
        int max = 0;
        int sum = 0;
        ListNode i = head; 
        ListNode j = head2;
        
        while(j != null){
            sum = i.val + j.val;
            if(sum > max) {
                max = sum;
            }
            i = i.next ;
            j = j.next ;
        }
        return max;
    }
}

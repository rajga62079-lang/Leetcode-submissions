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
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode t1 = slow.next;
        slow.next = null;
        t1 = reverse(t1);
        ListNode dummy = new ListNode(-1);
        ListNode d = dummy;
        ListNode temp1 = head;
        ListNode temp2 = t1;
        while(temp2 != null){
            d.next = temp1;
            temp1 = temp1.next;
            d = d.next;
            d.next = temp2;
            temp2 = temp2.next;
            d = d.next;
        }
        d.next = temp1;
    }
    public static ListNode reverse(ListNode head){
        ListNode current = head;
        ListNode forward = null;
        ListNode previous = null;
        while(current != null){
            forward = current.next;
            current.next = previous;
            previous = current;
            current = forward;
        }
        return previous;
    }
}

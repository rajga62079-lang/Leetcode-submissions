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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode first = dummy;
        for(int i = 1 ; i < (left) ; i++){
            first = first.next;
        }
        ListNode second = first.next;
        ListNode current = second;
        ListNode previous = null;
        ListNode forward = null;
        for(int i = 1 ; i <= (right - left + 1) ; i++){
            forward = current.next;
            current.next = previous;
            previous = current;
            current = forward;
        }
        first.next = previous;
        second.next = current;
        return dummy.next;
    }
}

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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null ) return null;
        if(head.next == null) return head;
        
        ListNode slow = head;
        ListNode fast = head;
        ListNode temp = head;
        int n = 0;
        int size = 0;
        while(temp != null){
            size++;
            temp= temp.next;
        }

        k = k % size;
        if(k == 0) return head;
        while(n < k){
            fast = fast.next;
            n++;
        }
        while(fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }
        ListNode t = slow.next;
        slow.next = null;
        fast.next = head;
        return t;
    }
}

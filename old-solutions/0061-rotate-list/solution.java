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
        ListNode slow = head;
        ListNode fast = head;
        if(head == null) return null;
        if(k == 0 || k == size(head)) return head;
        k = k % size(head);
        if(head.next == null || k== 0) return head;
        for(int i = 1 ; i <= k + 1 ; i++){
            fast = fast.next;
        }
        while(fast != null){
            fast = fast.next;
            slow = slow.next;
        }
        ListNode a = slow.next;
        slow.next = null;
        ListNode temp = a ;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = head;
        return a;
    }
    public static int size(ListNode head){
        ListNode temp = head;int size = 0;
        while(temp != null){
            temp = temp.next;
            size++;
        }
        return size;
    }
}

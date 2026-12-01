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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode temp = head;
        if(head.next == null && n ==1) return null;
        if(n == size(head)) return head.next;
        int len = size(head);
        for(int i = 0 ; i < len - n -1; i++ ){
            temp = temp.next;
        }
        if(temp.next != null) temp.next = temp.next.next;
        else temp.next = null;
        return dummy.next;

    }
    public static int size(ListNode head){
        int size = 0;
        ListNode temp1 = head;
        while(temp1 != null){
            temp1 = temp1.next;
            size++;
        }
        return size ;
    }
}

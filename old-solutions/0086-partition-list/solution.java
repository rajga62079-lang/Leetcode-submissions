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
    public ListNode partition(ListNode head, int x) {
        ListNode less = new ListNode(-1);
        ListNode more = new ListNode(-1);
        ListNode t = head;
        ListNode l = less;
        ListNode m = more;
        while(t != null){
            if(t.val < x){
                l.next = t;
                l = l.next;
            }else{
                m.next = t;
                m = m.next;
            }
            t = t.next;
        }
        l.next = more.next;
        m.next = null;
        return less.next;
    }
}

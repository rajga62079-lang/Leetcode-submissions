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
        ListNode temp1 = head;
        ListNode dummy1 = new ListNode(-1);
        ListNode dummy2 = new ListNode(-1);
        ListNode t = dummy1;
        ListNode p = dummy2;
        while(temp1 != null){
            if(temp1.val < x){
                t.next = temp1;
                t = temp1;
                temp1 = temp1.next;
            }else{
                p.next = temp1;
                p = temp1;
                temp1 = temp1.next;
            }
        }
        p.next = null;
        t.next = dummy2.next;
        return dummy1.next;
    }
}

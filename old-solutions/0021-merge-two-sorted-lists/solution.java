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
    public ListNode mergeTwoLists(ListNode head1, ListNode head2) {
        ListNode i = head1;
        ListNode j = head2;
        ListNode dummy = new ListNode(-1);
        ListNode t = dummy;
        while(i != null && j != null){
            if(i.val <= j.val){
                t.next = i;
                i = i.next;
            }else{
                t.next = j;
                j = j.next;
            }
            t = t.next;
        }
        if(j == null) t.next = i;
        else t.next = j;
        return dummy.next;
    }
}

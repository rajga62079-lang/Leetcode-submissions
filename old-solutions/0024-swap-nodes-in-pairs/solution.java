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
    public ListNode swapPairs(ListNode head) {
        if(head == null) return null;
        if(head.next == null) return head;
        ListNode temp = head;
        ListNode dummy1 = new ListNode(-1);
        ListNode t = dummy1;
        ListNode x = dummy1;
        ListNode dummy2 = new ListNode(-1);
        ListNode y = dummy2;
        ListNode p = dummy2; int i = 1;
        while(temp != null){
            if(i % 2 == 1){
                t.next = temp;
                t = temp; 
            }else {
                p.next = temp;
                p= temp;   
            }
            temp = temp.next; 
            i++;
        }
        t.next = null;
        p.next = null;
        x = dummy1.next;
        y = dummy2.next;
        while(x != null && y != null){
            temp = y.next;
            y.next = x;
            y = temp;
            t = x.next;
            x.next = (y != null) ? y:t;
            x=t;
        }
        return dummy2.next;
    }
}

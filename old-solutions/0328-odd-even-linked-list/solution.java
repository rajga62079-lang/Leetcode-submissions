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
    public ListNode oddEvenList(ListNode head) {
        ListNode dummy1 = new ListNode(-1);
        ListNode t = dummy1;
        ListNode dummy2 = new ListNode(-1);
        ListNode p = dummy2;
        ListNode temp = head; 
        int i = 1;
        while(temp != null){
            if(i % 2 == 1){
                t.next = temp;
                t = temp;
                temp = temp.next; i++;
            }else{
                p.next = temp;
                p = temp;
                temp = temp.next;i++;
            }
        }
        p.next = null;
        t.next = dummy2.next;
        return dummy1.next;
    }
}

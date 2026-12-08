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
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode temp = head;
        int n = size(head);
        int SplitSize = n/k;
        int RemainingSize= n % k;
        ListNode[] list = new ListNode[k];
        ListNode prev = null;
        ListNode current = head;
        ListNode ans = head;
        for(int i = 0 ; i < k ; i++){
            list[i] = ans;
            int l = SplitSize;
            if(RemainingSize > 0 ){
                l++;
                RemainingSize--;
            }
            int j = 0 ;
            while(j < l){
                prev = current;
                current = current.next;
                j++;
            }
            if(prev != null && prev.next != null){
                prev.next = null;
            }
            ans = current;
        }
        return list;

    }
    public static int size(ListNode h){
        ListNode t = h;
        int n = 0;
        while(t!= null){
            n++;
            t = t.next;
        }
        return n;
    }
}

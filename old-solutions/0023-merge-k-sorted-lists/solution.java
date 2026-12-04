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
    public ListNode mergeKLists(ListNode[] lists) {
        ArrayList<ListNode> arr = new ArrayList<>();
        for(ListNode n : lists) arr.add(n);
        if(arr.size() == 0) return null;
        while(arr.size() > 1){
            ListNode a = arr.get(arr.size()-1);
            arr.remove(arr.size()-1);
            ListNode b = arr.get(arr.size()-1);
            arr.remove(arr.size()-1);
            ListNode c = merge(a,b);
            arr.add(c);
        }
        return arr.get(0);
    }
    public static ListNode merge(ListNode head1 , ListNode head2){
        ListNode dummy = new ListNode(-1);
        ListNode d = dummy;
        ListNode t1 = head1;
        ListNode t2 = head2;
        while(t1 != null && t2 != null){
            if(t1.val <= t2.val){
                d.next = t1;
                t1 = t1.next;
            }else{
                d.next = t2;
                t2 = t2.next;
            }
            d = d.next;
        }
        if(t1 == null) d.next = t2;
        else d.next = t1;
        return dummy.next;
    }
}

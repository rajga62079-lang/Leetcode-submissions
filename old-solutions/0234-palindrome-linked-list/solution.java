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
    public ListNode reverse(ListNode head){
        ListNode previous = null;
        ListNode current = head;
        ListNode forward = null;
        while(current != null){
            forward = current.next;
            current.next = previous;
            previous = current;
            current = forward;
        }
        return previous;
    }
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode head2 = slow.next;
        slow.next = null;
        head2 = reverse(head2);
        ListNode i = head;
        ListNode j = head2;
        while(j != null){
            if(i.val != j.val) return false;
            i= i.next;
            j = j.next;
        }
        return true;


// second method ;;;;;
    

        // ArrayList<Integer> arr = new ArrayList<>();
        // ListNode temp = head;
        // while(temp != null){
        //     arr.add(temp.val);
        //     temp = temp.next;
        // }
        // int j = arr.size() - 1;
        // int i = 0;
        // while(i < j){
        //     if(!arr.get(i).equals(arr.get(j))) return false;
        //     i++; j--;
        // }
        // return true;
    }
}

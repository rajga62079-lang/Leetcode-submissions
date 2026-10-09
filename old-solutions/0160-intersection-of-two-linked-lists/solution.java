/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode temp1 = headA;
        ListNode temp2 = headB;
        int n1 = size(headA);
        int n2 = size(headB);
        if(n1 > n2) {
            while(n1 != n2) {
                temp1 = temp1.next;
                n1--;
            }
        }
        else if(n2 > n1){
            while(n1 != n2){
                temp2 = temp2.next;
                n2--;
            }
        }
        while(temp1 != temp2 ){
            temp1 = temp1.next ;
            temp2 = temp2.next;
        }
        return temp1;
    }
    public int size(ListNode head){
        ListNode temp = head;
        int size = 0;
        while(temp != null){
            temp = temp.next;
            size++;
        }
        return size;
    }
}

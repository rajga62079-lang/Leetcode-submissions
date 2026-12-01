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
        while(temp1 != temp2){
            if(n2 > n1){
                temp2 = temp2.next;
                n2--;
            }
            else{
                temp1 = temp1.next;
                n1--;
            }
        }
        if(temp1 == null && temp2 == null) return null;
        else return temp1;

    }
    public static int size(ListNode head){
        ListNode temp = head;
        int size = 0 ;
        while(temp != null){
            temp = temp.next;
            size++;
        }
        return size;
    }
}

/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        if(head == null) return head;
        Node current = head;
        while(current != null){
            if(current.child == null) current = current.next;
            else{
                Node fwd = current.next;
                Node c = flatten(current.child);
                current.child = null;
                current.next = c;
                c.prev = current;
                Node temp = c;
                while(temp.next != null){
                    temp = temp.next;
                }
                temp.next = fwd;
                if(fwd != null) fwd.prev = temp;
                current = fwd;
            }
        }
        return head;
    }
}

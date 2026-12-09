/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node temp = head;
        Node d1 = new Node(-1);
        Node a = d1;
        while(temp != null){
            // creating deep copy::
            Node t = new Node(temp.val);
            a.next = t;
            temp = temp.next;
            a = a.next;
        }
        Node first = d1.next;
        Node d2 = new Node(-2);
        Node b = d2;
        Node t1 = head;
        Node t2 = d1.next;
        while(t2 != null){
            b.next = t1;
            b = b.next;
            t1 = t1.next;
            b.next = t2;
            b = b.next;
            t2 = t2.next;
        }
        Node n = head;
        Node m = first;
        while(m != null ){
           if(n.random != null )m.random = n.random.next;
           else if(n.random == null) m.random = null;
           n = m.next;
           m = (n != null) ? n.next : null;
        }
        Node t111 = new Node(-12);
        Node t222 = new Node(-11);
        Node t11 = t111;
        Node t22 = t222;
        Node tt = head;
        while(tt != null){
            t11.next = tt;
            t11 = t11.next;
            tt = tt.next;

            t22.next = tt;
            t22 = t22.next;
            tt = tt.next;
        }
        t11.next = null;
        return t222.next;
    }
}

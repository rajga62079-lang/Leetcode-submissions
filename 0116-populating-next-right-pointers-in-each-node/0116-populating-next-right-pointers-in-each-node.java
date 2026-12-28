/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    class pair{
        Node node ;
        int level;
        pair(Node node , int level){
            this.node = node ;
            this.level = level;
        }
    }
    public Node connect(Node root1) {
        if(root1 == null) return root1;
        if(root1.left == null && root1.right == null) return root1;
        Queue<pair> q = new LinkedList<>();
        Node root = root1;
        int currlevel = 0;
        q.add(new pair(root,0));
        while(q.size() > 0){
            pair front = q.remove();
            // linking only if levels are same::
            if(q.size() > 0 && q.peek().level == front.level){
                front.node.next = q.peek().node;
            }
            if(front.node.left != null) q.add(new pair(front.node.left , front.level+1));
            if(front.node.right != null) q.add(new pair(front.node.right , front.level+1));
        }
        return root1;
    }
}
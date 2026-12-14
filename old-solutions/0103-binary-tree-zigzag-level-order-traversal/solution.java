/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public class pair{
        TreeNode node;
        int level;
        public pair(TreeNode node , int level){
            this.node = node;
            this.level = level;
        }
    }
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null) return ans;
        Queue<pair> q = new LinkedList<>();
        q.add(new pair(root , 0));
        int currlevel = 0;
        ArrayList<Integer> temp = new ArrayList<>();
        while(q.size() > 0){
            pair front = q.remove();
            if(front.level != currlevel){
                if(currlevel % 2 == 1){
                    Collections.reverse(temp);
                }
                ans.add(new ArrayList<>(temp));
                temp.clear();
                currlevel++;
            }
            temp.add(front.node.val);
            if(front.node.left != null) q.add(new pair(front.node.left , front.level + 1));
            if(front.node.right != null) q.add(new pair(front.node.right, front.level + 1));
        }
        if(currlevel % 2 == 1) Collections.reverse(temp);
        ans.add(new ArrayList<>(temp));
        return ans;
    }
}

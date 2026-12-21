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
    public static class pair{
        TreeNode node;
        int level;
        public pair(TreeNode node , int level){
            this.node = node;
            this.level = level;
        }
    }
    public List<Double> averageOfLevels(TreeNode root) {
        ArrayList<Double> ans = new ArrayList<>();
        path(root , ans);
        return ans;
    }
    public static void path(TreeNode root , ArrayList<Double> ans){
        if(root == null) return;
        Queue<pair> q = new LinkedList<>();
        int currlevel = 0;
        double total = 0; double non = 0;
        q.add(new pair(root , 0));
        while(q.size() > 0){
            pair front = q.remove();
            if(currlevel != front.level){
                double avg = total/non;
                ans.add(avg);
                total = 0;
                non = 0;
                currlevel++;
            }
            total += front.node.val; non++;
            if(front.node.left != null) q.add(new pair(front.node.left , front.level + 1));
            if(front.node.right != null) q.add(new pair(front.node.right , front.level + 1));
        }
        double avg = total/non;
        ans.add(avg);

    }
}

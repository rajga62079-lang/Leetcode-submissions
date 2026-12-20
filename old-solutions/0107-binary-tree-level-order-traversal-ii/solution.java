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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        
        List<List<Integer>> ans = new ArrayList<>();
        if(root ==null) return ans;
        List<Integer> arr = new ArrayList<>();
        path(root , arr , ans);
        Collections.reverse(ans);
        return ans;
    }
    public static void path(TreeNode root , List<Integer> arr , List<List<Integer>> ans){
        // if(root.left == null && root.right == null) return;
        Queue<pair> q = new LinkedList<>();
        int currlevel = 0;
        q.add(new pair(root , 0));
        while(q.size() > 0){
            pair front = q.remove();
            if(currlevel != front.level){
                currlevel++;
                ArrayList<Integer> list = new ArrayList<>();
                list.addAll(arr);
                ans.add(list);
                arr.clear();
            }
            arr.add(front.node.val);
            if(front.node.left != null) q.add(new pair(front.node.left , front.level + 1));
            if(front.node.right != null) q.add(new pair(front.node.right , front.level + 1));
        }
        ArrayList<Integer> list = new ArrayList<>();
        list.addAll(arr);
        ans.add(list);
    }
}

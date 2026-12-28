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
    public List<Integer> rightSideView(TreeNode root) {
    //     List<Integer> ans = new ArrayList<>();
    //     if(root == null) return ans;
    //     // int level = level(root);
    //     view(root , 0 , ans);
    //     return ans;

    // }
    // public static void view(TreeNode root , int level , List<Integer> ans){
    //         if(root == null) return ;
    //         if(level >= ans.size()) {
    //             ans.add(root.val);
    //         }
    //         else ans.set(level , root.val);
    //         view(root.left , level+1 , ans);
    //         view(root.right , level+1 ,ans);

        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        view(root , 0 , ans);
        return ans;

    }
    public void view(TreeNode root , int level  , List<Integer> ans){
        if(root == null) return ;
        if(level >= ans.size()) ans.add(root.val);
        else ans.set(level , root.val);
        view(root.left , level + 1 , ans);
        view(root.right , level + 1 , ans);

    }
    // public static int level(TreeNode root){
    //     if(root == null) return 0;
    //     return 1 + Math.max(level(root.left) , level(root.right));
    // }
}
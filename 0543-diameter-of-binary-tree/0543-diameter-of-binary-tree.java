
class Solution {
    public int max ;
    public int diameterOfBinaryTree(TreeNode root) {
        max = 0;
        diameter(root);
        return max;
    }
    public  int diameter(TreeNode root){
        if(root == null) return 0;
        int left = diameter(root.left);
        int right = diameter(root.right);
        max = Math.max(max , left + right);
        return 1 + Math.max(left , right);
    }
}
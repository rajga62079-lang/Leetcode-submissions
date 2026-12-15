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
    public int sumRootToLeaf(TreeNode root) {
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        ArrayList<Integer> arr1 = new ArrayList<>();
        atb(root , arr1 ,arr);
         int result = 0;
        for(ArrayList<Integer> i : arr){
            int num = 0;
            for(int j : i){
                num = num * 2 + j;
            }
            result = num + result;
        }
        return result;
    }
    public static void atb(TreeNode root , ArrayList<Integer> arr1 , ArrayList<ArrayList<Integer>> arr){
        if(root == null) return ;
        arr1.add(root.val);
        if(root.left == null && root.right == null){
            ArrayList<Integer> list = new ArrayList<>();
            list.addAll(arr1);
            arr.add(list);
        }
        atb(root.left , arr1 , arr);
        atb(root.right , arr1 , arr);
        arr1.remove(arr1.size() - 1);
    }
}

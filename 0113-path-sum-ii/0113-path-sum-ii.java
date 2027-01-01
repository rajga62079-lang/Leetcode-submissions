
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null  ) return ans;
        path(root , target ,new ArrayList<>() ,  ans);
        return ans;
    }
    public static void path(TreeNode root , int target ,List<Integer> a , List<List<Integer>> ans ){
        if(root == null ) return;
        // Queue<Integer> q = new LinkedList<>();
        // List<Integer> a = new ArrayList<>();
        a.add(root.val);
        if(root.left == null && root.right == null){
            if(root.val == target){
                ans.add(new ArrayList<>(a));
                // a.clear();
            }
            // a.clear();
        }
        path(root.left , target - root.val, a, ans);
        path(root.right , target - root.val , a , ans);
        a.remove(a.size() - 1);
    }
}
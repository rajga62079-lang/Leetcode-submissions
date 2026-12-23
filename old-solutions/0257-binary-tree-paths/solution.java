class Solution {
    public class pair{
        TreeNode node;
        String path;
        public pair(TreeNode node , String path ){
            this.node = node;
            this.path = path;
        }
    }
    public List<String> binaryTreePaths(TreeNode root) {
       Queue<pair> q = new LinkedList<>();
       ArrayList<String> ans = new ArrayList<>();
       q.add(new pair(root , ""+root.val));
       int currlevel = 0;
       while(q.size() > 0){
            pair front = q.remove();
            if(front.node.left == null && front.node.right == null) {
                ans.add(front.path);
            }
            if(front.node.left != null) q.add(new pair(front.node.left ,front.path + "->"+ front.node.left.val ));
            if(front.node.right != null) q.add(new pair(front.node.right ,front.path + "->"+ front.node.right.val ));
       }
       return ans;
    }
}

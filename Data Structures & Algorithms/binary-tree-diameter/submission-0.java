class Solution {
    int max = 0;
    public int diameterOfBinaryTree(TreeNode root) {
         solve(root);
         return max;
    }
    public int solve(TreeNode root){
        if(root==null) return 0;
        int c1 = solve(root.left);
        int c2 = solve(root.right);
        max = Math.max(max,c1 + c2);
        return 1 + Math.max(c1,c2);
    }
}

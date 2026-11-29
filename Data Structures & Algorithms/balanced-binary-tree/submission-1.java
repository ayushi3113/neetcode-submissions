class Solution {
    boolean flag = true;
    public boolean isBalanced(TreeNode root) {
        solve(root);
        return flag;
    }
    public int solve(TreeNode root){
        if(root==null) return 0;
        int left = solve(root.left);
        int right = solve(root.right);
        if(Math.abs(left-right)>1){
            flag  = false;
        }
        return 1 + Math.max(left,right);
    }
}
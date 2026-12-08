class Solution {
    int count = 0;
    public int goodNodes(TreeNode root) {
        helper(root,Integer.MIN_VALUE);
        return count;
    }
    public void helper(TreeNode root,int val){
        if(root==null) return ;
        if(root.val >=val){
            count++;
            val = Math.max(root.val,val);
        }
        helper(root.left,val);
        helper(root.right,val);
    }
}
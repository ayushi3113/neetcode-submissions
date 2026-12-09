class Solution {
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> st = new ArrayList<>();
        helper(root,st);
        return st.get(k-1);
    }
    public void helper(TreeNode root,List<Integer> st){
        if(root==null) return ;
        helper(root.left,st);
        st.add(root.val);
        helper(root.right,st);
    }
}
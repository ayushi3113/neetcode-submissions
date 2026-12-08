class Solution {
    public List<List<Integer>> st = new ArrayList<>();
    public List<List<Integer>> levelOrder(TreeNode root) {
        traversal(root,0);
        return st;
    }
    public void traversal(TreeNode root,int depth){
        if(root==null) return;
        if(st.size()==depth){
            st.add(new ArrayList<>());
        }
        st.get(depth).add(root.val);
        traversal(root.left,depth+1);
        traversal(root.right,depth+1);
    }
}

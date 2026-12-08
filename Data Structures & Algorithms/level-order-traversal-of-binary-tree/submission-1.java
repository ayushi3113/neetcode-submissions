class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> st = new ArrayList<>();
        if(root==null) return st;
        Deque<TreeNode> st1 = new ArrayDeque<>();
        st1.offerLast(root);
        while(!st1.isEmpty()){
            int nodes = st1.size();
            List<Integer> inner = new ArrayList<>(nodes);
            for(int i = nodes;i>0;i--){
                    TreeNode curr = st1.pollFirst();
                    inner.add(curr.val);
                    if(curr.left!=null) st1.offerLast(curr.left);
                    if(curr.right!=null) st1.offerLast(curr.right);
            }
            st.add(inner);
        }
        return st;
    }
}
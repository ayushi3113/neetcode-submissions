class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> st = new ArrayList<>();
        if(root==null) return st;
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offerLast(root);
        while(!q.isEmpty()){
            int x = q.size();
            for(int i = 0;i<x;i++){
                TreeNode curr = q.pollFirst();
                if(i==0){
                    st.add(curr.val);
                }
                if(curr!=null && curr.right!=null )q.offerLast(curr.right);
                if(curr!=null && curr.left!=null)q.offerLast(curr.left);
            }
        }
        return st;
    }
}
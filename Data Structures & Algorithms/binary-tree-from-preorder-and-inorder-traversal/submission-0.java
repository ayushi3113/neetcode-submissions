class Solution {
    int count = 0;
    Map<Integer,Integer> st1 = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = inorder.length;
        for(int i =0;i<n;i++){
            st1.put(inorder[i],i);
        }
        return helper(preorder,0,n-1);
    }
    public TreeNode helper(int[]preorder,int st,int end){
        if(st>end) return null;
        int value = preorder[count++];
        TreeNode root = new TreeNode(value);
        int idx = st1.get(value);
        root.left = helper(preorder,st,idx-1);
        root.right = helper(preorder,idx+1,end);
        return root;
    }
}
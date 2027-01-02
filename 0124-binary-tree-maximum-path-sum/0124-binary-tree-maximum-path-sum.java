class Solution {
    int ans=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        helper(root);
        return ans;
    }
    public int helper(TreeNode root){
        if(root==null) return 0;

        int l=Math.max(0,helper(root.left));
        int r=Math.max(0,helper(root.right));

        int curr=root.val+ l+r;

        ans=Math.max(ans,curr);

        return root.val+Math.max(l,r);
    }
}
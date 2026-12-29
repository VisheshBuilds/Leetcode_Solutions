class Solution {
    class Node{
        Node left;
        Node right;
    }
    public void insert(Node root,int num){
        Node curr=root;
        for(int i=31;i>=0;i--){
            int ith=(num>>i)&1;
            if(ith==0){
                if(curr.left==null) curr.left=new Node();
                curr=curr.left;
            }
            else{
                if(curr.right==null) curr.right=new Node();
                curr=curr.right;
            }
        }
    }
    public int maxi(Node root,int num){
        Node curr=root;
        int ans=0;
        for(int i=31;i>=0;i--){
            int bit=(num >> i) & 1;
            //opposite bit
            if(bit==0){
                if(curr.right!=null){
                    ans+=(int)(Math.pow(2,i));
                    curr=curr.right;
                }
                else curr=curr.left;
            }
            else{
                if(curr.left!=null){
                    ans +=(int)(Math.pow(2,i));
                    curr=curr.left;
                }
                else curr=curr.right;
            }
        }
        return ans;
    }
    public int findMaximumXOR(int[] nums) {
        int n=nums.length,ans=0;
        Node root=new Node();
        for(int i=0;i<n;i++){
            insert(root,nums[i]);
        }
        for(int i=0;i<n;i++){
            int temp=maxi(root,nums[i]);
            ans=Math.max(ans,temp);
        }
        return ans;
    }
}
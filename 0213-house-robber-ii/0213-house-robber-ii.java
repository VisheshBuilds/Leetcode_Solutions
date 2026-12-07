class Solution {
    private int[] dp;
    public int helper(int[] nums,int i,int n){
        if(i>=n) return 0;
        if(dp[i]!=-1) return dp[i];

        int one=nums[i]+helper(nums,i+2,n);
        int two=helper(nums,i+1,n);
        return dp[i]=Math.max(one,two);
    }
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        dp=new int[n];

        Arrays.fill(dp,-1);
        int f=helper(nums,0,n-1);
        Arrays.fill(dp,-1);
        int s=helper(nums,1,n);

        return Math.max(f,s);
    }
}
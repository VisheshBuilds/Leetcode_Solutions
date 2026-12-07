class Solution {
    private int[] dp;
    public int helper(int[] nums,int i){
        int n=nums.length;
        if(i>=n) return 0;
        if(dp[i]!=-1) return dp[i];

        int one=nums[i]+helper(nums,i+2);
        int two=helper(nums,i+1);
        return dp[i]=Math.max(one,two);
    }
    public int rob(int[] nums) {
        int n=nums.length;
        dp=new int[n];
        Arrays.fill(dp,-1);

        return helper(nums,0);
    }
}
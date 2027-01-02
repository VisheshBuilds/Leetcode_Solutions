class Solution {
    public int subsetXORSum(int[] nums) {
        return helper(nums,0,0);
    }
    public int helper(int[] nums,int i,int num){
        int n=nums.length;
        if(i==n){
            return num;
        }

        int nottake=helper(nums,i+1,num);
        int take=helper(nums,i+1,num^nums[i]);
        return nottake+take;
    }
}
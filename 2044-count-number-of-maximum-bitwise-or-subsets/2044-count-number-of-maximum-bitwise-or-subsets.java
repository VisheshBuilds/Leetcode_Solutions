class Solution {
    int ans,max;
    public int countMaxOrSubsets(int[] nums) {
        ans=0;
        max=0;
        helper(nums,0,0);
        return ans;
    }
    public void helper(int[] nums,int i,int num){
        int n=nums.length;
        if(i==n){
            if(max<num){
                max=num;
                ans=1;
                return;
            }
            else if(max==num){
                ans++;
                return;
            }
            else return;
        }

        helper(nums,i+1,num);

        helper(nums,i+1,num|nums[i]);

        return;
    }
}
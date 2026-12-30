class Solution {
    public int splitArray(int[] nums, int k) {
        int low=0,high=0,n=nums.length;
        for(int i=0;i<n;i++){
            low=Math.max(low,nums[i]);
            high +=nums[i];
        }

        while(low<=high){
            int mid=low-(low-high)/2;
            if(helper(nums,mid)<=k) high=mid-1;
            else low=mid+1;
        }
        return low;
    }
    public int helper(int[] nums,int cap){
        int n=nums.length,load=0,day=1;
        for(int i=0;i<n;i++){
            if(load+nums[i]<=cap){
                load +=nums[i];
            }
            else{
                day++;
                load=nums[i];
            }
        }
        return day;
    }
}
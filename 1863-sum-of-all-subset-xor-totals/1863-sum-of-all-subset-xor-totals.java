class Solution {
    public int subsetXORSum(int[] nums) {
        int or=0,n=nums.length;
        for(int i=0;i<n;i++){
            or |=nums[i];
        }

        or =or<<n-1;
        return or;
    }
}
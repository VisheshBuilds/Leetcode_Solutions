class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n=weights.length,maxi=0,sum=0;
        for(int i=0;i<n;i++){
            maxi=Math.max(maxi,weights[i]);
            sum +=weights[i];
        }
        int low=maxi,high=sum;
        while(low<=high){
            int mid=low-(low-high)/2;
            if(helper(weights,mid)<=days) high=mid-1;
            else low=mid+1;
        }
        return low;
    }
    public int helper(int[] weights,int cap){
        int day=1,load=0,n=weights.length;
        for(int i=0;i<n;i++){
             if(load+weights[i]<=cap){
                load +=weights[i];
             }
             else{
                load=weights[i];
                day++;
             }
        }
        return day;
    }
}
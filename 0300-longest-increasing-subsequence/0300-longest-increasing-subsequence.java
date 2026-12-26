class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        List<Integer> list=new ArrayList<>();

        for(int x:nums){
            if(list.isEmpty() || list.get(list.size()-1)<x) list.add(x);
            else{
                int idx=bs(list,x);
                list.set(idx,x);
            }
        }
        return list.size();
    }
    public int bs(List<Integer> list,int x){
        int l=0,r=list.size()-1;
        while(l<=r){
            int mid=l-(l-r)/2;
            if(list.get(mid)==x) return mid;
            else if(list.get(mid)<x) l=mid+1;
            else r=mid-1;
        }
        return l;
    }
}
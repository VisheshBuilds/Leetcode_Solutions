class Solution {
    int[][][] dp;
    public int findMaxForm(String[] strs, int m, int n) {
        int len=strs.length;
        int[] ones=new int[len];
        int[] zeroes=new int[len];
        int total0=0,total1=0;

        for(int i=0;i<len;i++){
            int one=0,zero=0;
            for(char ch:strs[i].toCharArray()){
               if(ch=='0') zero++;
               else one++;
            }
            ones[i]=one;
            zeroes[i]=zero;
            total0 +=zero;
            total1 +=one;
        }

        
        dp=new int[len+1][m+1][n+1];
        for(int j=0;j<=len;j++){
        for(int i=0;i<m+1;i++){ Arrays.fill(dp[j][i],-1);}
        }

        return helper(ones,zeroes,m,n,0);
    }
    public int helper(int[] ones,int[] zeroes,int m,int n,int i){
        int len=ones.length;
        if(i==len) return 0;
        
        if(dp[i][m][n]!=-1) return dp[i][m][n];
        int nottake=helper(ones,zeroes,m,n,i+1);
        int take=Integer.MIN_VALUE;
        if(ones[i]<=n && zeroes[i]<=m){
            take = 1 + helper(ones,zeroes,m-zeroes[i],n-ones[i],i+1);
        }
        return dp[i][m][n]=Math.max(nottake,take);
    }
}
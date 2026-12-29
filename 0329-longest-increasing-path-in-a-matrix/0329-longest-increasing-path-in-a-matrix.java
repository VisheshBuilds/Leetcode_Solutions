class Solution {
    int m,n,ans;
    int[][] dp;
    public int longestIncreasingPath(int[][] matrix) {
        m=matrix.length;n=matrix[0].length;
        ans=0;
        dp=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=-1;
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                ans =Math.max(ans,helper(matrix,i,j));
            }
        }
        return ans;
    }
    public int helper(int[][] matrix,int r,int c){
        if(dp[r][c]!=-1) return dp[r][c];
        int maxlen=1;
        if(r-1>=0 && matrix[r][c]<matrix[r-1][c]){
            maxlen=Math.max(maxlen,1+helper(matrix,r-1,c));
        }
        if(r+1<m && matrix[r][c]<matrix[r+1][c]){
            maxlen=Math.max(maxlen,1+helper(matrix,r+1,c));
        }
        if(c-1>=0 && matrix[r][c]<matrix[r][c-1]){
            maxlen=Math.max(maxlen,1+helper(matrix,r,c-1));
        }
        if(c+1<n && matrix[r][c] < matrix[r][c+1]){
            maxlen=Math.max(maxlen,1+helper(matrix,r,c+1));
        }
        return dp[r][c]=maxlen;
    }
}
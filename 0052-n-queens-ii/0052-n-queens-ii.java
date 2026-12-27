class Solution {
    int ans=0;
    public int totalNQueens(int n) {
        Character[][] board=new Character[n][n];
        for(Character[] i:board){
            Arrays.fill(i,'.');
        }
        helper(board,0);
        return ans;
    }
    public void helper(Character[][] board,int row){
        int n=board.length;
        if(row==n){
            ans++;
            return;
        }
        
        for(int col=0;col<n;col++){
            if(isSafe(board,row,col)){
                board[row][col]='Q';
                helper(board,row+1);
                board[row][col]='.';
            }
        }

    }
    public boolean isSafe(Character[][] board,int row,int col){
        for(int i=0;i<row;i++){
            if(board[i][col]=='Q') return false;
        }
        for(int i=row-1,j=col-1;i>=0&&j>=0;i--,j--){
            if(board[i][j]=='Q') return false;
        }
        for(int i=row-1,j=col+1;i>=0&&j<board.length;i--,j++){
            if(board[i][j]=='Q') return false;
        }
        return true;
    }
}
class Solution {
    public void solve(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        //  visited array
        char[][] vis=new char[m][n];
        //first and last row
        for(int j=0;j<n;j++){
            if(board[0][j]=='O')dfs(board,vis,0,j);
            if(board[m-1][j]=='O')dfs(board,vis,m-1,j);
        } 
        //first and last column
        for(int i=0;i<m;i++){
            if(board[i][0]=='O')dfs(board,vis,i,0);
            if(board[i][n-1]=='O')dfs(board,vis,i,n-1);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(vis[i][j]=='R') board[i][j]='O';
                else if(board[i][j]=='O') board[i][j]='X';
            }
        }
    }
    public void dfs(char[][] board,char[][] vis,int i,int j){
        int m=board.length;
        int n=board[0].length;
        //base condition
        if(i<0 || j<0)return;
        if(i>=m || j>=n)return;
        if(board[i][j]=='X')return;
        if(vis[i][j]=='R')return;
        vis[i][j]='R';
        dfs(board,vis,i+1,j);
        dfs(board,vis,i,j+1);
        dfs(board,vis,i-1,j);
        dfs(board,vis,i,j-1);
    }
}
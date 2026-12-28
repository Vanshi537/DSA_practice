class Pair{
    int row;
    int col;
    int tm;
    Pair(int row, int col,int tm){
        this.row=row;
        this.col=col;
        this.tm=tm;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<Pair> queue=new LinkedList<>();
        int m=grid.length;
        int n=grid[0].length;
        int [][] vis=new int[m][n];
        int freshCount=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    queue.add(new Pair(i,j,0));
                    vis[i][j]=2;
                }
                else{
                    vis[i][j]=0;
                }
                if(grid[i][j]==1)freshCount++;
            }
        }
        int tm=0;;
        int cnt=0;
        int[] drow={-1,0,+1,0};
        int[] dcol={0,+1,0,-1};
        while(!queue.isEmpty()){
            int r=queue.peek().row;
            int c=queue.peek().col;
            int t=queue.peek().tm;
            queue.remove();
            tm=Math.max(tm,t);
            
            for(int i=0;i<4;i++){
                int nrow=r+drow[i];
                int ncol=c+dcol[i];
                if(nrow>=0 && nrow<m && ncol>=0 && ncol<n && vis[nrow][ncol]!=2 && grid[nrow][ncol]==1){
                    queue.add(new Pair(nrow,ncol,t+1));
                    vis[nrow][ncol]=2;
                    cnt++;
                }
            }
        }
        if(cnt!=freshCount)return -1;
        return tm;
        
    }
}
class Solution {
    public int[][] updateMatrix(int[][] mat) {
        // multi source bfs
        int m=mat.length;
        int n=mat[0].length;
        int[][] vis=new int[m][n];
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]==0){
                    q.add(new int[]{i,j});
                    vis[i][j]=0;
                }
                else{
                    vis[i][j]=-1;
                }
            }
        }
        int[][] directions={
            {-1,0}, // up
            {1,0}, //down
            {0,-1}, //left
            {0,1} //right
        };
        while(!q.isEmpty()){
            int[] cell=q.poll();
            int x=cell[0];
            int y=cell[1];
            for(int[] dir:directions){
                int nx=x+dir[0];
                int ny=y+dir[1];
                if(nx>=0 && nx<m && ny>=0 && ny<n && vis[nx][ny]==-1){
                    vis[nx][ny]=vis[x][y]+1;
                    q.add(new int[]{nx,ny});
                }
            }
        }
        return vis;
    }
}
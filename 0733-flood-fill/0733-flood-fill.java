class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m=image.length;
        int n=image[0].length;
        int c=image[sr][sc];
        if(c==color)return image;
        dfs(sr,sc,c,color,image,m,n);
        return image;
    }
    public void dfs(int sr,int sc, int c,int color,int[][]image,int m, int n){
        if(sr<0 || sc<0)return;
        if(sr>=m || sc>=n)return;
        if(image[sr][sc]!=c)return;
        else{
            image[sr][sc]=color;
        }
        dfs(sr+1,sc,c,color,image,m,n);
        dfs(sr,sc+1,c,color,image,m,n);
        dfs(sr-1,sc,c,color,image,m,n);
        dfs(sr,sc-1,c,color,image,m,n);
    }
}
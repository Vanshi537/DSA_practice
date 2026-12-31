class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int[] vis=new int[numCourses];
        int[] isPath=new int[numCourses];
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] j: prerequisites){
            adj.get(j[1]).add(j[0]);
        }
        // we will see if cycle exists for any node return false
        for(int i=0;i<numCourses;i++){
            if(dfs(i,adj,vis,isPath)==true) return false;
        }
        return true;
    }
    public boolean dfs(int i,ArrayList<ArrayList<Integer>> adj,int[]vis,int[]isPath){
        vis[i]=1;
        isPath[i]=1;
        for(int adjNode: adj.get(i)){
            //if it's not visited
            if(vis[adjNode]==0){
                if(dfs(adjNode,adj,vis,isPath)==true)return true;
            }
            //if it's the  same path and again visited then their is a cycle
            else if(isPath[adjNode]==1)return true;
        }
        isPath[i]=0;
        return false;
    }
}
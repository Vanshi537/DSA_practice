class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj= new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] j: prerequisites){
            adj.get(j[1]).add(j[0]);
        }
        int[] vis=new int[numCourses];
        int[] isPath=new int[numCourses];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<numCourses;i++){
            if(vis[i]==0){
                if(dfs(i,adj,vis,isPath,st)){
                    return new int[0]; // it returns 0 for cycle 
                }
                
            }
        }
        int[] ans=new int[numCourses];
        int ind=0;
        while(!st.isEmpty()){
            ans[ind++]=st.pop();
        }
        return ans;
    }
    public boolean dfs(int i,ArrayList<ArrayList<Integer>> adj,int[]vis,int[] isPath,Stack<Integer>st){
        vis[i]=1;
        isPath[i]=1;
        for(int adjNode:adj.get(i)){
            if(vis[adjNode]==0){
                if(dfs(adjNode,adj,vis,isPath,st)==true) return true;
            }
            else if(isPath[adjNode]==1)return true;
        }
        isPath[i]=0;
        st.push(i);
        return false;
    }
}
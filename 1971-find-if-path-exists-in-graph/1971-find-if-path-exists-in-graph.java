class Solution {
  boolean  dfs(boolean []vis,int i,int d,List<List<Integer>> adj){
        if(i==d){
            return true;
    } 
        vis[i]=true;
        for(int neigh:adj.get(i)){
            if(!vis[neigh]){
                if(dfs(vis,neigh,d,adj)){
                    return true;
                }
            }
        }
        return false;
        
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        boolean []vis=new boolean[n];
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int []edge:edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        return  dfs(vis,source,destination,adj);
    

    }
}
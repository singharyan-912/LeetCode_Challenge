class Solution {
    int []dr={-1,1,0,0};
    int []dc={0,0,-1,1};
   boolean  isBoundary(int i,int j,int m,int n){
    if(i==0 || j==0 || i==m-1 || j==n-1){
        return true;
    }
    else{
        return false;
    }
   }
    void bfs(Queue<int []> q,boolean [][]vis,int[][] grid,int m,int n){
         while(!q.isEmpty()){
            int curr[]=q.poll();
            int r=curr[0];
            int c=curr[1];
            for(int k=0;k<4;k++){
                int nr=r+dr[k];
                int nc=c+dc[k];
                if(nr>=0 && nr<m && nc>=0 && nc<n && !vis[nr][nc] && grid[nr][nc]==1){
                     vis[nr][nc]=true;
                     q.add(new int[]{nr,nc});
                }
            }
         }
    }
    public int numEnclaves(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean [][]vis=new boolean[m][n];
        Queue<int []> q=new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!vis[i][j] && isBoundary(i,j,m,n) && grid[i][j]==1){
                    q.add(new int[]{i,j});
                    vis[i][j]=true;
                }
            }
        }
        bfs(q,vis,grid,m,n);
        int cell=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
               if(!vis[i][j] && grid[i][j]==1){
                   cell++;
               }
        }
    }
    return cell;
}
}
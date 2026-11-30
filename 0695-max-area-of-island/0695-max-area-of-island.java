class Solution {
    private int []dr={-1,1,0,0};
    private int []dc={0,0,-1,1};
    int bfs(boolean vis[][],Queue<int []> q,int[][] grid,int m,int n){
        int area=1;
        while(!q.isEmpty()){
            int []curr=q.poll();
            int r=curr[0];
            int c=curr[1];
            for(int k=0;k<4;k++){
                int nr=r+dr[k];
                int nc=c+dc[k];
                if(nr>=0 && nr<m && nc>=0 && nc<n && grid[nr][nc]==1 && !vis[nr][nc]){
                  area++;
                  vis[nr][nc]=true;
                  q.add(new int[]{nr,nc});
                }
            }
        }
        return area;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int maxarea=0;
        
        boolean vis[][]=new boolean[m][n];
        Queue<int []> q=new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!vis[i][j] && grid[i][j]==1){
                    vis[i][j]=true;
                    q.add(new int[]{i,j});
                   maxarea=Math.max(maxarea, bfs(vis,q,grid,m,n));
                }
            }
        }
        return maxarea;
    }
}
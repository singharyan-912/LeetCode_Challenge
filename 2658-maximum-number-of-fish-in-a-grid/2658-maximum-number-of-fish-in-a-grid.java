class Solution {
    int []dr={-1,1,0,0};
    int []dc={0,0,-1,1};
    int bfs(Queue<int []> q,boolean vis[][],int[][] grid,int m,int n){
          int fish=0;
        while(!q.isEmpty()){
            int curr[]=q.poll();
            int r=curr[0];
            int c=curr[1];
            fish+=grid[r][c];
            for(int k=0;k<4;k++){
                int nr=r+dr[k];
                int nc=c+dc[k];
                if(nr>=0 && nr<m && nc>=0 && nc<n && !vis[nr][nc] && grid[nr][nc]>0){
                    q.add(new int[]{nr,nc});
                    vis[nr][nc]=true;
                }
            }
        }
        return fish;
    }
    public int findMaxFish(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean vis[][]=new boolean[m][n];
        Queue<int []> q=new LinkedList<>();
        int maxfish=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                 if(!vis[i][j] && grid[i][j]>0){
                    q.add(new int[]{i,j});
                    vis[i][j]=true;
                    maxfish=Math.max( bfs(q,vis,grid,m,n),maxfish);
                 }
            }
        }
        return maxfish;
    }
}
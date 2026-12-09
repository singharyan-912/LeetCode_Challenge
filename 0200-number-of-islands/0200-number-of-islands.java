class Solution {
    private int []dr={-1,1,0,0};
    private int []dc={0,0,-1,1};
    void bfs(Queue<int []> q, boolean vis[][],char [][]grid,int m,int n){
        while(!q.isEmpty()){
            int []curr=q.poll();
            int r=curr[0];
            int c=curr[1];
            for(int k=0;k<4;k++){
                int nr=r+dr[k];
                int nc=c+dc[k];
                if(nr>=0 && nr<m && nc>=0 && nc<n && !vis[nr][nc] && grid[nr][nc]=='1'){
                    q.add(new int[]{nr,nc});
                    vis[nr][nc]=true;
                }
            }
        }
    }
    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        Queue<int []> q=new LinkedList<>();
        boolean vis[][]=new boolean[m][n];
        int island=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!vis[i][j] && grid[i][j]=='1'){
                    island++;
                    q.add(new int[]{i,j});
                    vis[i][j]=true;
                    bfs(q,vis,grid,m,n);
                }
            }
        }
       return island;
        

    }
}
class Solution {
    int []dr={-1,1,0,0};
    int []dc={0,0,-1,1};
    void bfs(boolean vis[][],Queue<int []> q,int m,int n,int [][]image,int oc,int color){
        while(!q.isEmpty()){
            int[]curr=q.poll();
            int r=curr[0];
            int c=curr[1];
            for(int k=0;k<4;k++){
                int nr=r+dr[k];
                int nc=c+dc[k];
                if(nr<m && nr>=0 && nc>=0 && nc<n && !vis[nr][nc] && image[nr][nc]==oc){
                    vis[nr][nc]=true;
                    image[nr][nc]=color;
                    q.add(new int[]{nr,nc});
                }
            }
        }
 }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int oc=image[sr][sc];
        if(oc==color){
            return image;
        }
        int m=image.length;
        int n=image[0].length;
        boolean vis[][]=new boolean[m][n];
        Queue<int[]> q=new LinkedList<>();
        vis[sr][sc]=true;
        image[sr][sc]=color;
        q.add(new int[]{sr,sc});
        bfs(vis,q,m,n,image,oc,color);
        return image;
    }
}
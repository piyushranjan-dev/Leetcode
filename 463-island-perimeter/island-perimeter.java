class Solution {
    public int islandPerimeter(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        boolean[][] visited=new boolean[n][m];
        int[][] dir={{-1,0},{0,1},{1,0},{0,-1}};
        int ma=0;
        for (int i=0;i<n;i++){
            for (int j=0;j<m;j++){
                if (grid[i][j]==1&&!visited[i][j]){
                    int p=helper(grid,visited,i,j,n,m,dir);
                    ma= Math.max(ma,p);
                }
            }
        }
        return ma;
    }
    int helper(int[][] grid,boolean[][]visited,int i,int j,int n,int m,int[][] dir){
        Queue<int[]> q=new LinkedList<>();
        q.offer(new int[]{i,j});
        visited[i][j]=true;
        int p=0;
        while(!q.isEmpty()) {
            int[] curr=q.remove();
            int x=curr[0];
            int y=curr[1];
            for(int a=0;a<4;a++) {
                int k=x+dir[a][0];
                int l=y+dir[a][1];
                if(k>=0&&k<n&&l>=0&&l<m&&grid[k][l]==1&&!visited[k][l]) {
                    visited[k][l] = true;
                    q.offer(new int[]{k,l});
                }else if(k < 0 || k >= n || l < 0 || l >= m ||
   grid[k][l] == 0) {

    p++;
}
            }
        }
        return p;
    }
}
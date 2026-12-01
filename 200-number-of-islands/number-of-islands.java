class Solution {
    public int numIslands(char[][] grid) {
        int[][] g=new int[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                g[i][j]=grid[i][j]-'0';
            }
        }
        int n=grid.length;
        int m=grid[0].length;
       boolean[][] visit=new boolean[n][m];
       int[][] rc=new int[4][2];
       rc[0][0]=-1;
       rc[1][0]=0;
       rc[2][0]=1;
       rc[3][0]=0;
       rc[0][1]=0;
       rc[1][1]=1;
       rc[2][1]=0;
       rc[3][1]=-1;
       int count=0;
       for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(visit[i][j]==false&&g[i][j]==1){
                    count++;
                    helper(i,j,g,visit,grid.length,grid[0].length,rc);
                }
            }
        }
        return count;
    }
    void helper(int i,int j,int[][] g,boolean[][] v,int n,int m,int[][] rc){
        v[i][j]=true;
        Queue<int[]> q=new LinkedList<>();
        q.offer(new int[]{i,j});
        while(!q.isEmpty()){
            int[] curr=q.remove();
            int x=curr[0];
            int y=curr[1];
            for(int a=0;a<4;a++){
                int k=x+rc[a][0];
                int l=y+rc[a][1];
                if(k>=0&&k<n&&l>=0&&l<m&&g[k][l]==1&&v[k][l]==false){
                q.offer(new int[]{k,l});
                v[k][l]=true;
                }
            }
        }

    }
}
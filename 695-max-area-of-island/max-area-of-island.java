class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int mx=0;
        for (int i=0;i<grid.length;i++) {
            for (int j=0;j<grid[0].length;j++) {
                if (grid[i][j]!=0) mx=Math.max(mx,helper(grid,i,j));
            }
        }
        return mx;
    }
    int helper(int[][] g,int i,int j){
        if (i==-1||i==g.length||j==-1||j==g[0].length||g[i][j]==0) return 0;
        g[i][j] = 0;
        return 1+helper(g,i-1,j)+helper(g,i,j-1)+helper(g,i+1,j)+helper(g,i,j+1);
    }
}
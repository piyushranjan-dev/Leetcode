class Solution {
    Boolean[][][] dp;
    public boolean hasValidPath(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        dp=new Boolean[m][n][m+n];
        return helper(grid,0,0,0);
    }
    boolean helper(char[][] grid,int i,int j,int c){
        int m=grid.length;
        int n=grid[0].length;
        if (i>=m||j>=n){
            return false;
        }
        if(grid[i][j]=='('){
            c++;
        }else{
            c--;
        }
        if(c<0) return false;
        // if(c>m-1-i+n-1-j) return false;
        if(i==m-1&&j==n-1) return c==0;
        if(dp[i][j][c]!=null){
            return dp[i][j][c];
        }
        boolean d=helper(grid,i+1,j,c);
        boolean r=helper(grid,i,j+1,c);
        return dp[i][j][c]=d||r;
    }
}

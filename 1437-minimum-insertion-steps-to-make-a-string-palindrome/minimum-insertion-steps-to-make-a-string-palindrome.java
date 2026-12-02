class Solution {
    public int minInsertions(String s) {
String rev = new StringBuilder(s).reverse().toString();
        int n=s.length();
        int[][] dp=new int[n][n];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        int ans=helper(rev,s,0,0,dp);
        return n-ans;
    }
    int helper(String rev,String s,int i,int j,int[][] dp){
        if(i==s.length()||j==rev.length()){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s.charAt(i)==rev.charAt(j)){
            return dp[i][j]=1+helper(rev,s,i+1,j+1,dp);
        }
        return dp[i][j]=Math.max(helper(rev,s,i+1,j,dp),helper(rev,s,i,j+1,dp));
    }
}
class Solution {
    public int minDistance(String word1, String word2) {
        Integer[][] dp=new Integer[word1.length()+1][word2.length()+1];
        return helper(dp,word1,word2,word1.length(),word2.length());
    }
    int helper(Integer[][] dp,String word1,String word2,int i,int j){
        if(i==0) return j;
        if(j==0) return i;
        if(dp[i][j]!=null) return dp[i][j];
        if(word1.charAt(i-1)==word2.charAt(j-1)) return dp[i][j]=helper(dp,word1,word2,i-1,j-1);

        int de=helper(dp,word1,word2,i-1,j)+1;
        int in=helper(dp,word1,word2,i,j-1)+1;
        int re=helper(dp,word1,word2,i-1,j-1)+1;
        return dp[i][j]=Math.min(in,Math.min(de,re));
    }
}
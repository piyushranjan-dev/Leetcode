class Solution {
    public int change(int amount, int[] coins) {
       int[][] dp=new int[coins.length][amount+1];
        for(int[] i:dp){
            Arrays.fill(i,-1);
        }
       return helper(coins.length-1,coins,amount,dp);
    }
    int helper(int i,int[] coin,int amount,int[][] dp){
        if(i==0){
            if(amount%coin[i]==0){
                return 1;
            }else return 0;
        }
        if(dp[i][amount]!=-1){
            return dp[i][amount];
        }
        int take=0;
        if(amount>=coin[i]){
             take=helper(i,coin,amount-coin[i],dp);
        }
        int notTake=helper(i-1,coin,amount,dp);
        return dp[i][amount]=take+notTake;
    }
}
class Solution {
    public int coinChange(int[] coins, int amount) {
        Integer[][] dp=new Integer[coins.length+1][amount+1];
     Arrays.sort(coins);
        int ans=helper(dp,amount,coins.length-1,coins);
         if(ans==Integer.MAX_VALUE) return -1;
         else return ans;
    }
    int helper(Integer[][] dp,int amount,int i,int[] coins){
        if(amount<=0) return 0;
            if(i<0) return Integer.MAX_VALUE;
            if(dp[i][amount]!=null) return dp[i][amount];
            int take=Integer.MAX_VALUE;
            if(amount>=coins[i]){
               int ans=helper(dp,amount-coins[i],i,coins);
                if(ans!=Integer.MAX_VALUE) take=ans+1;
            }

              int nt=helper(dp,amount,i-1,coins);
            return dp[i][amount]=Math.min(take,nt);
    }
}
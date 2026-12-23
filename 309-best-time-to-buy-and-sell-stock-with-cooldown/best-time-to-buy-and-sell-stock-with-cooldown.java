
class Solution {
    int[] dp;
    public int maxProfit(int[] prices) {
        int n = prices.length;
        dp = new int[n];
        Arrays.fill(dp,-1);
        return helper(prices,n,0);
    }
    public int helper(int[] prices,int n,int i) {
        if (i>=n){
            return 0;
        }
        if (dp[i]!=-1){
            return dp[i];
        }
        int nt=helper(prices,n,i+1);
        int take=0;
        for (int j=i+1;j<n;j++){
            int profit=prices[j]-prices[i]+helper(prices, n,j+2);

            take=Math.max(take, profit);
        }

        return dp[i]=Math.max(take,nt);
    }
}
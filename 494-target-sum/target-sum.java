class Solution {
    public int findTargetSumWays(int[] arr, int diff) {
           int sum=0;
        for(int i:arr){
            sum+=i;
        }
        if(sum-diff<0||(sum - diff) % 2 != 0){
            return 0;
        }
        return helper(arr,(sum-diff)/2);
       
    }
    int helper(int[] arr,int d){
        int n=arr.length;
        int[][] dp=new int[n+1][d+1];
        for(int[] i:dp){
            Arrays.fill(i,-1);
        }
        return help(dp,0,d,arr);
    }
    int help(int[][] dp,int i,int d,int[] arr){
        if(i==arr.length){
            if(d==0) return 1;
            return 0;
        }
        if(dp[i][d]!=-1) return dp[i][d];
        int take=0;
        if(arr[i]<=d) take=help(dp,i+1,d-arr[i],arr);
        int nT=help(dp,i+1,d,arr);
        return dp[i][d]=take+nT;
    }
}
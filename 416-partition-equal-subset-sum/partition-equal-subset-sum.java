class Solution {
    public boolean canPartition(int[] arr) {
       int sum=0;
        for(int i:arr){
            sum+=i;
        }
        if(sum%2!=0) return false;
        return helper(arr,(sum/2));
       
    }
    boolean helper(int[] arr,int d){
        int n=arr.length;
        Boolean[][] dp=new Boolean[n+1][d+1];
        return help(dp,0,d,arr);
    }
    boolean help(Boolean[][] dp,int i,int d,int[] arr){
        if(i==arr.length){
            if(d==0) return true;
            return false;
        }
        if(dp[i][d]!=null) return dp[i][d];
        boolean take=false;
        if(arr[i]<=d) take=help(dp,i+1,d-arr[i],arr);
        boolean nT=help(dp,i+1,d,arr);
        return dp[i][d]=take||nT;
    }
}
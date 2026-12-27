class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
       return helper(nums,goal,nums.length)-helper(nums,goal-1,nums.length);
    }
    int helper(int[] nums,int goal,int n){
        if(goal<0) return 0;
        int l=0;
        int r=0;
        int sum=0;
        int c=0;
        while(r<n){
            sum+=nums[r];
            while(sum>goal){
                sum-=nums[l];
                l++;
            }
           c+=r-l+1;
            r++;
        }
        return c;
    }
}
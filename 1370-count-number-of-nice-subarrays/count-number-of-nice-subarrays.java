class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0) nums[i]=0;
            else nums[i]=1;
        }
        return helper(nums,k)-helper(nums,k-1);
    }
    int helper(int[] nums,int k){
        int l=0;
        int r=0;
        int sum=0;
        int c=0;
        int n=nums.length;
        while(r<n){
            sum+=nums[r];
            while(sum>k){
                sum-=nums[l];
                l++;
            }
           c+=r-l+1;
            r++;
        }
        return c;
    }
}
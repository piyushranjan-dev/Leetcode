class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++){
            int m=nums[i];
            int min=nums[i];
            for(int j=i;j<nums.length;j++){
                m=Math.max(m,nums[j]);
                min=Math.min(min,nums[j]);
                sum+=(long)(m-min);
            }
        }
        return sum;
    }
}
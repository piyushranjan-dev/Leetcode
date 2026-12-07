class Solution {
    public int missingInteger(int[] nums) {
        int sum=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]+1){
                sum+=nums[i];
            }else{
                break;
            }
        }
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            if(sum==nums[i]) sum++;
        }
        return sum;
    }
    // private boolean contains(int[] nums,int target){
    //     for(int i:nums){
    //         if(i==target){
    //             return true;
    //         }
    //     }
    //     return false;
    // }
}
class Solution {
    public int[] runningSum(int[] nums) {
        int[] PSA = new int[nums.length];
        PSA[0] = nums[0];
        for(int i=1;i<nums.length;i++){
            PSA[i] = PSA[i-1]+nums[i];
        }
        return PSA;
    }
}
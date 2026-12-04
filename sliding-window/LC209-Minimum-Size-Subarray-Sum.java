class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i=0;
        int j=0;
        int sum = 0;
        int min = nums.length+1;
        while(j<nums.length) {
            while(j<nums.length && sum<target) {
                sum = sum + nums[j];
                j++;
            }
            if(sum<target && j==nums.length) return min==nums.length+1?0:min;
            
            while(sum-nums[i] >= target) {
                sum = sum - nums[i];
                i++;
            }
            min = Math.min(j-i, min);
            
            sum = sum - nums[i];
            i = i+1;
        }
        return min;
    }
}
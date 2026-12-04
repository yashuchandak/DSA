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

    /*
     * Alternative, cleaner way to handle the minimum:
     * - Initialize min to Integer.MAX_VALUE.
     * - Update min only when a valid window is found.
     * - After processing all windows, return 0 if min was never updated.
     *
     * This avoids the special early return inside the loop and separates
     * window processing from the "no valid subarray" result handling.
     *
     * public int minSubArrayLen1(int target, int[] nums) {
     *     int i = 0;
     *     int j = 0;
     *     int sum = 0;
     *     int min = Integer.MAX_VALUE;
     *
     *     while (j < nums.length) {
     *         while (j < nums.length && sum < target) {
     *             sum += nums[j];
     *             j++;
     *         }
     *
     *         while (sum - nums[i] >= target) {
     *             sum -= nums[i];
     *             i++;
     *         }
     *
     *         if (sum >= target) {
     *             min = Math.min(min, j - i);
     *         }
     *
     *         sum -= nums[i];
     *         i++;
     *     }
     *
     *     return min == Integer.MAX_VALUE ? 0 : min;
     * }
     */
}
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum = 0;
        for(int n=0; n<k; n++) {
            sum = sum + nums[n];
        }
        double max = sum;
        for(int i=1; i+(k-1)<nums.length; i++) {
            sum = sum - nums[i-1] + nums[i+(k-1)];
            if(sum > max) {
                max = sum;
            } 
        }
        
        return max/k;        
    }
}
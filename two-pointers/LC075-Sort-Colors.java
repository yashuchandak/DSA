class Solution {

    // Approach 1: Frequency counting.
    public void sortColors(int[] nums) {
        int count0 = 0;
        int count1 = 0;
        for(int n : nums) {
            if(n == 0) {
                count0++;
            } else if(n == 1) {
                count1++;
            }
        }
        int i = 0;
        while(i<count0) {
            nums[i] = 0;
            i++;
        }
        while(i<count0+count1) {
            nums[i] = 1;
            i++;
        }
        for(; i<nums.length; i++) {
            nums[i] = 2;
        }    
    }

    // Approach 2: Dutch National Flag Algorithm (three-way partitioning).
    public void sortColors1(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length-1;
        while(mid<=high) {
            if(nums[mid] == 0) {
                nums[mid] = nums[low];
                nums[low] = 0;
                low++;
                mid++;    
            } else if(nums[mid] == 1) {
                mid++;
            } else {
                nums[mid] = nums[high];
                nums[high] = 2;
                high--;
            }
        }    
    }
}
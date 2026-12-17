class Solution {
    public int maximum(int[] nums) {
        int max = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }
        return max;
    }

    // Helper method to calculate the sum of ceiling divisions for a given divisor
    public int getDivisionSum(int[] nums, int divisor) {
        int sum = 0;
        for (int num : nums) {
            sum += (num + divisor - 1) / divisor; // Integer ceiling division
        }
        return sum;
    }

    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = maximum(nums);

        while (low < high) {
            int mid = low + (high - low) / 2;
            
            if (getDivisionSum(nums, mid) <= threshold) {
                high = mid; // mid is valid, try finding an even smaller divisor
            } else {
                low = mid + 1; // sum is too big, we need a larger divisor
            }
        }
        
        return low; // When low == high, we've found the smallest valid divisor
    }
}

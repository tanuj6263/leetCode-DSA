class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = -1, last = -1;
        
        // 1. Find first occurrence
        int low = 0, high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                first = mid;      
                high = mid - 1;  
            } else if (nums[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        
        // Optimization: If target wasn't found at all, no need to search for last
        if (first == -1) {
            return new int[]{-1, -1};
        }

        //  Reset pointers 
        low = 0;
        high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                last = mid;       
                low = mid + 1; 
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        
        return new int[]{first, last};
    }
}

class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        int target = Integer.MAX_VALUE;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Left half is sorted
            if (nums[low] <= nums[mid]) {
                target = Math.min(target, nums[low]);
                low = mid + 1; // Search the unsorted right half
            } 
            // Right half is sorted
            else {
                target = Math.min(target, nums[mid]);
                high = mid - 1; // Search the unsorted left half
            }
        }

        return target;
    }
}

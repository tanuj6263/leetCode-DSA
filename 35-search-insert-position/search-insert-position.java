class Solution {
    public int searchInsert(int[] nums, int target) {
        int n = nums.length;
        int low = 0, high = n - 1;
        int ans = n;

        while (low <= high) {
            int mid = low + (high - low) / 2; // Prevents integer overflow

            if (nums[mid] >= target) {
                ans = mid;      // Potential answer found, look left for earlier index
                high = mid - 1;
            } else {
                low = mid + 1;  // Target must be to the right
            }
        }
        return ans;
    }
}

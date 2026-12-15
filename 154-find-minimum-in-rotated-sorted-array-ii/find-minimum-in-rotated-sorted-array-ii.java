class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        int target = Integer.MAX_VALUE;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Handle duplicates when we cannot tell which half is sorted
            if (nums[low] == nums[mid] && nums[mid] == nums[high]) {
                target = Math.min(target, nums[low]);
                low++;
                high--;
                continue;
            }

            // Left half is sorted
            if (nums[low] <= nums[mid]) {
                target = Math.min(target, nums[low]);
                low = mid + 1;
            }
            // Right half is sorted
            else {
                target = Math.min(target, nums[mid]);
                high = mid - 1;
            }
        }
        return target;
    }
}

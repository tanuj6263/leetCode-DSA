import java.util.*;
class Solution {
    public void helper(List<Integer> current, int[] nums, int idx, List<List<Integer>> result) {
        if (idx == nums.length) {
            // Add a copy of the current subset to the final result
            result.add(new ArrayList<>(current));
            return;
        }

        // Choice 1: Include nums[idx]
        current.add(nums[idx]);
        helper(current, nums, idx + 1, result);

        // Backtrack: remove the element before exploring the next choice
        current.remove(current.size() - 1);

        // Choice 2: Exclude nums[idx]
        helper(current, nums, idx + 1, result);
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        helper(new ArrayList<>(), nums, 0, result);
        return result;
    }
}

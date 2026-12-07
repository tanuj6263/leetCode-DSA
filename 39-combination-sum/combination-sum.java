class Solution {
    void helper(int[] candidates, int target, int index, List<List<Integer>> ans, List<Integer> output) {
        // Base case: valid combination found
        if (target == 0) {
            ans.add(new ArrayList<>(output));
            return;
        }
        
        // Base case: reached the end of the array without hitting target
        if (index == candidates.length) {
            return;
        }

        // Choice 1: Pick the current element (stay at 'index' to allow reuse)
        if (candidates[index] <= target) {
            output.add(candidates[index]);
            helper(candidates, target - candidates[index], index, ans, output);
            output.remove(output.size() - 1); // Backtrack
        }

        // Choice 2: Skip the current element (move to 'index + 1')
        helper(candidates, target, index + 1, ans, output);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        helper(candidates, target, 0, ans, output);
        return ans;
    }
}


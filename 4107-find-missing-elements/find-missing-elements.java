import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

class Solution {
    public List<Integer> helper(int[] arr, int low, int high) {
        ArrayList<Integer> ans = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        
        for (int ele : arr) {
            set.add(ele);
        }
        
        for (int i = low; i <= high; i++) {
            if (!set.contains(i)) {
                ans.add(i);
            }
        }
        return ans;
    }

    public List<Integer> findMissingElements(int[] nums) {
        int high = Integer.MIN_VALUE;
        int low = Integer.MAX_VALUE;
        
        for (int ele : nums) {
            if (ele > high) {
                high = ele;
            }
            if (ele < low) {
                low = ele;
            }
        }
        
        return helper(nums, low, high);
    }
}

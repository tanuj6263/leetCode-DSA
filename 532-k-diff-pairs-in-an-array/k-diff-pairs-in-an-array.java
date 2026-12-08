/*class Solution {
    public int findPairs(int[] nums, int k) {
        if (k < 0) return 0;
        HashSet<Integer>set=new HashSet<>();
        int count = 0;
        for(int ele:nums){
            int rem= k-ele;
             int rem2= k+ele;
                    if(set.contains(rem)||set.contains(rem2)){
                        count++;
                    } 
                    set.add(ele);
        }
       return count; 
    }
}*/
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int findPairs(int[] nums, int k) {
        if (k < 0) return 0;

        Set<Integer> seen = new HashSet<>();
        Set<Integer> pairs = new HashSet<>(); // Stores the smaller number of each unique pair

        for (int ele : nums) {
            // Check (ele - k, ele)
            if (seen.contains(ele - k)) {
                pairs.add(ele - k);
            }
            // Check (ele, ele + k)
            if (seen.contains(ele + k)) {
                pairs.add(ele);
            }
            seen.add(ele);
        }

        return pairs.size();
    }
}

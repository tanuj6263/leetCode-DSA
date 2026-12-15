class Solution {
    public int findMin(int[] nums) {
        int  target= Integer.MAX_VALUE;
        int ans= 0;
        for(int i=0;i<nums.length;i++){
             ans= Math.min(target,nums[i]);
             target= ans;
        }
      return ans;  
    }
}
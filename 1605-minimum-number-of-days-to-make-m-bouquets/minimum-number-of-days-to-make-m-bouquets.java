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

    public int minimum(int[] nums) {
        int min = nums[0]; 
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < min) {
                min = nums[i];
            }
        }
        return min;
    }
    public boolean possible(int[] arr, int day, int m, int k) {
        int cnt = 0;      
        int bouquets = 0; 

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] <= day) {
                cnt++;
                if (cnt == k) {
                    bouquets++;
                    cnt = 0; 
                }
            } else {
                cnt = 0; 
            }
        }
        return bouquets >= m;
    }

    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        
        
        if ((long) m * k > n) {
            return -1;
        }

        int low = minimum(bloomDay);
        int high = maximum(bloomDay);

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (possible(bloomDay, mid, m, k)) {
                high = mid - 1; 
            } else {
                low = mid + 1;  
            }
        }

        return low;
    }
}

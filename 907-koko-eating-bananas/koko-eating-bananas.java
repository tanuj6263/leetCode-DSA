class Solution {
    public int largest(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            max = Math.max(max, arr[i]);
        }
        return max;
    }

    public long hour(int[] arr, int x) {
        long totalhrs = 0;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            // Integer ceiling division: ceil(arr[i] / x)
            totalhrs += (arr[i] + x - 1) / x; 
        }
        return totalhrs;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = largest(piles);

        while (low <= high) {
            int mid = low + (high - low) / 2;
            long totalhrs = hour(piles, mid);

            if (totalhrs <= h) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}

class Solution {
    int capacity(int[] arr, int cap) {
        int day = 1, load = 0;
        for (int i = 0; i < arr.length; i++) {
            if (load + arr[i] > cap) {
                day++;
                load = arr[i];
            } else {
                load += arr[i];
            }
        }
        return day;
    }

    int maxi(int[] arr) {
        int high = Integer.MIN_VALUE;
        for (int i : arr) {
            if (i > high) {
                high = i;
            }
        }
        return high;
    }

    int sum(int[] arr) {
        int add = 0;
        for (int i : arr) {
            add = add + i;
        }
        return add;
    }

    public int shipWithinDays(int[] weights, int days) {
        int low = maxi(weights);
        int high = sum(weights);
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int daysOf = capacity(weights, mid);
            if (daysOf <= days) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}

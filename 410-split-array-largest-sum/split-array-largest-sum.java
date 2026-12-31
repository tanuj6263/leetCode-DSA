class Solution { 
    int sum(int[] arr) {
        int
         sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    int largest(int[] arr) {
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }int countStudents(int[] arr, long maxPages) {
        int stu = 1;
        int pagesStudent = 0;
        for (int i = 0; i < arr.length; i++) {
            if (pagesStudent + arr[i] <= maxPages) {
                pagesStudent += arr[i];
            } else {
                stu++;
                pagesStudent = arr[i];
            }
        }
        return stu;
    }
    public int splitArray(int[] nums, int k) {
         if (k > nums.length) return -1;

        int low = largest(nums);
        int high = sum(nums);

        while (low <= high) {
        int mid = low + (high - low) / 2;
            int currStu = countStudents(nums, mid);

            if (currStu > k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low;
    }
}
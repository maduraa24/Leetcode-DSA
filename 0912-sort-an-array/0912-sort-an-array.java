class Solution {
    public int[] sortArray(int[] nums) {
        // An array with 0 or 1 number is already sorted.
        if (nums.length <= 1)
            return nums;

        // Find the middle of the array.
        int mid = nums.length / 2;

        // Make arrays for the left and right halves.
        int[] left = new int[mid];
        int[] right = new int[nums.length - mid];

        // Copy the first half into left.
        for (int i = 0; i < mid; i++) {
            left[i] = nums[i];
        }

        // Copy the second half into right.
        for (int i = mid; i < nums.length; i++) {
            right[i - mid] = nums[i];
        }

        // Sort both halves.
        sortArray(left);
        sortArray(right);

        // i reads left, j reads right, k writes into nums.
        int i = 0, j = 0, k = 0;

        // Compare the current numbers and copy the smaller one.
        while (i < left.length && j < right.length) {
            if (left[i] < right[j]) {
                nums[k] = left[i];
                k++;
                i++;
            } else {
                nums[k] = right[j];
                k++;
                j++;
            }
        }

        // Copy any numbers left in the left half.
        while (i < left.length)
            nums[k++] = left[i++];

        // Copy any numbers left in the right half.
        while (j < right.length)
            nums[k++] = right[j++];

        // Return the sorted array.
        return nums;
    }
}
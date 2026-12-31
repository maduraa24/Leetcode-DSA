class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        if (n == 0) return;

        k %= n;
        // k is given, but it can be larger than the array length. Rotating an array of length n by n steps brings it back to the same order, so we only need the remainder: k % n.

        // For example, with 7 numbers, rotating 10 steps is the same as rotating 10 % 7 = 3 steps.

        // For any array of length 7, rotating it end 10 times gives the same result as rotating it end 3 times

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    public void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
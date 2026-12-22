class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        if (n <= 1) return;
        k %= n;
        if (k == 0) return;

        reverse(nums, 0, n - 1);     // 1. Reverse whole array
        reverse(nums, 0, k - 1);     // 2. Reverse first k elements (now the rotated prefix)
        reverse(nums, k, n - 1);     // 3. Reverse remaining n - k elements
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
}
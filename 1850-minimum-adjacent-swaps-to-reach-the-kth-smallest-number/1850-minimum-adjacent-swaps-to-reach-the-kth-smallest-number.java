class Solution {
    public int getMinSwaps(String num, int k) {
        char[] target = num.toCharArray();
        for (int i = 0; i < k; i++) {
            nextPermutation(target);
        }

        char[] original = num.toCharArray();
        int swaps = 0;
        int n = original.length;

        for (int i = 0; i < n; i++) {
            if (original[i] != target[i]) {
                int j = i + 1;
                while (original[j] != target[i]) {
                    j++;
                }
                while (j > i) {
                    char temp = original[j];
                    original[j] = original[j - 1];
                    original[j - 1] = temp;
                    j--;
                    swaps++;
                }
            }
        }

        return swaps;
    }

    private void nextPermutation(char[] nums) {
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        if (i >= 0) {
            int j = nums.length - 1;
            while (nums[j] <= nums[i]) {
                j--;
            }
            swap(nums, i, j);
        }
        reverse(nums, i + 1, nums.length - 1);
    }

    private void swap(char[] nums, int i, int j) {
        char temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void reverse(char[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start++, end--);
        }
    }
}
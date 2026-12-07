class Solution {
    public int minElement(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int digit = nums[i];
            int sum = 0;
            while (digit > 0) {
                int d = digit % 10;
                sum += d;
                digit /= 10;
            }

            nums[i] = sum;
        }

        int min = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (min > nums[i]) {
                min = nums[i];
            }
        }

        return min;
    }
}
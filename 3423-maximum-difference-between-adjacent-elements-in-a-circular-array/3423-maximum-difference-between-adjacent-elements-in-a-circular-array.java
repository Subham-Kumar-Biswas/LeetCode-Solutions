class Solution {
    public int maxAdjacentDistance(int[] nums) {
        int n = nums.length;
        int maxDiff = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int nextIndex = (i + 1) % n;
            int diff = Math.abs(nums[i] - nums[nextIndex]);
            if (maxDiff < diff) {
                maxDiff = diff;
            }
        }

        return maxDiff;
    }
}
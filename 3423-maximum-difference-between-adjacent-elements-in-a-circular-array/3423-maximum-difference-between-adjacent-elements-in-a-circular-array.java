class Solution {
    public int maxAdjacentDistance(int[] nums) {
        int maxDiff = Integer.MIN_VALUE;
        for (int i = 1; i < nums.length; i++) {
            int diff = nums[i - 1] - nums[i];
            if (maxDiff < Math.abs(diff)) {
                maxDiff = Math.abs(diff);
            }
        }

        int wrapDiff = Math.abs(nums[nums.length - 1] - nums[0]);
        if (wrapDiff > maxDiff) {
            maxDiff = wrapDiff;
        }

        return maxDiff;
    }
}
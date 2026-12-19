class Solution {
    public List<List<Integer>> permute(int[] nums) {
        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>();
        int[] current = new int[n];
        boolean[] used = new boolean[n];

        backtrack(nums, 0, current, used, result);
        return result;
    }

    private void backtrack(int[] nums, int depth, int[] current, boolean[] used, List<List<Integer>> result) {
        if (depth == nums.length) {
            List<Integer> perm = new ArrayList<>();

            for (int val : current) {
                perm.add(val);
            }
            result.add(perm);
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }

            used[i] = true;

            current[depth] = nums[i];

            backtrack(nums, depth + 1, current, used, result);
            used[i] = false;
        }
    }
}
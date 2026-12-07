class Solution {
    public boolean makesquare(final int[] nums) {
        int sum = 0;
        for (final int num : nums) sum += num;
        if (sum % 4 != 0) return false;

        final int target = sum / 4;

        Arrays.sort(nums);
        if (nums[nums.length-1] > target) return false;

        final int[] vals = new int[4];
        return dfs(nums, vals, target, 0);
    }

    private boolean dfs(final int[] nums, final int[] vals, final int target, final int i) {
        if (i == nums.length) return true;

        for (int j = 0; j < 4; ++j)
            if (vals[j] + nums[i] <= target) {
                vals[j] += nums[i];
                if (dfs(nums, vals, target, i+1)) return true;
                vals[j] -= nums[i];
            } else break;

        return false;
    }
}
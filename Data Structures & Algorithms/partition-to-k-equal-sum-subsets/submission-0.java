class Solution {
    public boolean canPartitionKSubsets(final int[] nums, final int k) {
        int sum = 0;
        for (final int num : nums) sum += num;
        if (sum % k != 0) return false;
        final int target = sum / k;
        final int[] sums = new int[k];

        Arrays.sort(nums);
        return dfs(nums, 0, sums, target);
    }

    private boolean dfs(final int[] nums, final int i, final int[] sums, final int target) {
        if (i == nums.length) return true;

        for (int j = 0; j < sums.length; ++j)
            if (sums[j] + nums[i] <= target) {
                sums[j] += nums[i];
                if (dfs(nums, i+1, sums, target)) return true;
                sums[j] -= nums[i];
            } else break;

        return false;
    }
}
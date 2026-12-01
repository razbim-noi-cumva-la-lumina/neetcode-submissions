class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        final List<List<Integer>> acc = new ArrayList<>();
        Arrays.sort(nums);
        boolean[] seen = new boolean[nums.length];
        dfs(acc, new ArrayList<>(), nums, seen);
        return acc;
    }

    private void dfs(
        final List<List<Integer>> acc,
        final List<Integer> candidate,
        final int[] nums,
        final boolean[] seen
    ) {
        if (candidate.size() == nums.length) {
            acc.add(new ArrayList<>(candidate));
            return;
        }

        for (int j = 0; j < nums.length; ++j) {
            if (seen[j] || (j > 0 && nums[j] == nums[j-1] && !seen[j-1])) continue;

            seen[j] = true;
            candidate.add(nums[j]);
            dfs(acc, candidate, nums, seen);
            seen[j] = false;
            candidate.remove(candidate.size() - 1);
        }
    }
}
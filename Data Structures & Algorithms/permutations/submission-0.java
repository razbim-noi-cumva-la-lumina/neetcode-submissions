class Solution {
    public List<List<Integer>> permute(final int[] nums) {
        final List<List<Integer>> acc = new ArrayList<>();
        dfs(acc, new LinkedHashSet<>(), nums);
        return acc;
    }

    private void dfs(
        final List<List<Integer>> acc,
        final LinkedHashSet<Integer> candidate,
        final int[] nums
    ) {
        if (candidate.size() == nums.length) {
            acc.add(new ArrayList<>(candidate));
            return;
        }

        for (int j = 0; j < nums.length; ++j) {
            if (candidate.contains(nums[j])) continue;

            candidate.add(nums[j]);
            dfs(acc, candidate, nums);
            candidate.remove(nums[j]);
        }
    }
}

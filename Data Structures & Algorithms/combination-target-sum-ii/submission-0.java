class Solution {
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        final List<List<Integer>> acc = new ArrayList<>();
        Arrays.sort(nums);
        dfs(acc, new ArrayList<>(), nums, 0, target);
        return acc;
    }

    private void dfs(final List<List<Integer>> acc, final List<Integer> cur, final int[] nums, int i, int target) {
        if (target == 0) {
            acc.add(new ArrayList<>(cur));
            return;
        }
        if (i >= nums.length || target < 0) return;
        for (int j = i; j < nums.length; ++j) {
            if (nums[j] > target) break;
            if (j > i && nums[j] == nums[j-1]) continue;
            cur.add(nums[j]);
            dfs(acc, cur, nums, j+1, target - nums[j]);
            cur.remove(cur.size()-1);
        }

    }
}

class Solution {
    public List<List<Integer>> subsetsWithDup(final int[] nums) {
        final List<List<Integer>> acc = new ArrayList<>();
        Arrays.sort(nums);
        dfs(acc, new ArrayList<>(), nums, 0);
        return acc;
    }

    private void dfs(
        final List<List<Integer>> acc,
        final List<Integer> cur,
        final int[] nums,
        final int i
    ) {
        acc.add(new ArrayList<>(cur));
        for (int j = i; j < nums.length; ++j) {
            if (j > i && nums[j] == nums[j-1]) continue;
            cur.add(nums[j]);
            dfs(acc, cur, nums, j+1);
            cur.remove(cur.size()-1);
        }
    }
}

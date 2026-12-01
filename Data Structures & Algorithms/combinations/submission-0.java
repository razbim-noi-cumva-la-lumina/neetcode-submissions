class Solution {
    public List<List<Integer>> combine(final int n, final int k) {
        final List<List<Integer>> acc = new ArrayList<>();
        dfs(acc, new ArrayList<>(), k, n, 0);
        return acc;
    }

    private void dfs(
        final List<List<Integer>> acc,
        final List<Integer> candidate,
        final int k,
        final int n,
        final int i
    ) {
        if (candidate.size() == k) {
            acc.add(new ArrayList<>(candidate));
            return;
        }

        for (int j = i+1; j <= n; ++j) {
            candidate.add(j);
            dfs(acc, candidate, k, n, j);
            candidate.remove(candidate.size()-1);
        }
    }
}
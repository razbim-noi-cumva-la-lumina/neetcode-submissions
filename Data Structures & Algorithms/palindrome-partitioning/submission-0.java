class Solution {
    public List<List<String>> partition(final String s) {
        final List<List<String>> acc = new ArrayList<>();
        dfs(acc, new ArrayList<>(), s.toCharArray(), 0);
        return acc;
    }

    private void dfs(
        final List<List<String>> acc,
        final List<String> cur,
        final char[] s,
        final int i
    ) {
        if (i >= s.length) {
            acc.add(new ArrayList<>(cur));
            return;
        }

        for (int j = i, len=1; j < s.length; ++j, ++len)
            if (isPalindrome(s, i, j)) {
                cur.add(new String(s, i, len));
                dfs(acc, cur, s, j+1);
                cur.remove(cur.size() - 1);
            }
    }

    private boolean isPalindrome(
        final char[] s,
        int l, int r
    ) {
        while (l < r) {
            if (s[l] != s[r]) return false;
            ++l;
            --r;
        }
        return true;
    }
}

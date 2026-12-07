class Solution {
    private static final int[][] DIR = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    
    public boolean exist(final char[][] board, final String word) {
        for (int r = 0; r < board.length; ++r)
            for (int c = 0; c < board[0].length; ++c)
                if (board[r][c] == word.charAt(0) && dfs(board, word, r, c, 0))
                    return true;
        
        return false;
    }

    private boolean dfs(
        final char[][] board, 
        final String word,
        final int r,
        final int c,
        final int i
    ) {
        if (i == word.length()) return true;
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length)
            return false;
        if (board[r][c] == '#' || board[r][c] != word.charAt(i)) return false;

        for (final int[] dir : DIR) {
            final char chr = board[r][c];
            board[r][c] = '#';
            final boolean result = dfs(board, word, r+dir[0], c+dir[1], i+1);
            board[r][c] = chr;
            if (result) return true;
        }

        return false;
    }
}

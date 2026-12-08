class Solution {
    public List<List<String>> solveNQueens(final int n) {
        final List<List<String>> acc = new ArrayList<>();

        final char[][] board = new char[n][n];
        for (int i = 0; i < n; ++i)
            Arrays.fill(board[i], '.');

        bt(acc, board, 0, new HashSet<>(), new HashSet<>(), new HashSet<>());
        return acc;
    }

    private void bt(
        final List<List<String>> acc,
        final char[][] board,
        final int row,
        final Set<Integer> cols,
        final Set<Integer> main,
        final Set<Integer> anti

    ) {
        if (row == board.length) {
            final List<String> res = new ArrayList<>();
            for (final char[] line : board)
                res.add(new String(line));
            acc.add(res);
            return;
        }

        for (int col = 0; col < board.length; ++col)
            if (!cols.contains(col)) {
                final int mainIndex = row + col;
                final int antiIndex = row - col;
                if (!main.contains(mainIndex) && !anti.contains(antiIndex)) {
                    cols.add(col);
                    main.add(mainIndex);
                    anti.add(antiIndex);
                    board[row][col] = 'Q';

                    bt(acc, board, row+1, cols, main, anti);

                    cols.remove(col);
                    main.remove(mainIndex);
                    anti.remove(antiIndex);
                    board[row][col] = '.';
                }
            }
    }
}

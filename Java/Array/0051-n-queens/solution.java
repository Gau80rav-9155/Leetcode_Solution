class Solution {
    List<List<String>> ans = new ArrayList<>();
    char[][] board;
    boolean[] cols;
    boolean[] diag1;
    boolean[] diag2;
    int n;

    public List<List<String>> solveNQueens(int n) {
        this.n = n;

        board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');

        cols = new boolean[n];
        diag1 = new boolean[2 * n];
        diag2 = new boolean[2 * n];

        dfs(0);
        return ans;
    }

    private void dfs(int row) {
        if (row == n) {
            List<String> cur = new ArrayList<>();
            for (char[] r : board) {
                cur.add(new String(r));
            }
            ans.add(cur);
            return;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row - col + n;
            int d2 = row + col;

            if (cols[col] || diag1[d1] || diag2[d2]) continue;

            cols[col] = diag1[d1] = diag2[d2] = true;
            board[row][col] = 'Q';

            dfs(row + 1);

            board[row][col] = '.';
            cols[col] = diag1[d1] = diag2[d2] = false;
        }
    }
}
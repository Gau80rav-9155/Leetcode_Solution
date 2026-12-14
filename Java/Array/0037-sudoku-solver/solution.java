class Solution {
    boolean[][] rows = new boolean[9][9];
    boolean[][] cols = new boolean[9][9];
    boolean[][] boxes = new boolean[9][9];

    public void solveSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != '.') {
                    int num = board[i][j] - '1';
                    int box = (i / 3) * 3 + (j / 3);
                    rows[i][num] = cols[j][num] = boxes[box][num] = true;
                }
            }
        }
        solve(board);
    }

    private boolean solve(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    int box = (i / 3) * 3 + (j / 3);

                    for (int num = 0; num < 9; num++) {
                        if (!rows[i][num] && !cols[j][num] && !boxes[box][num]) {

                            board[i][j] = (char)(num + '1');
                            rows[i][num] = cols[j][num] = boxes[box][num] = true;

                            if (solve(board)) return true;

                            board[i][j] = '.';
                            rows[i][num] = cols[j][num] = boxes[box][num] = false;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}
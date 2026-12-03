class Solution {
    static int count = 0;
    public int totalNQueens(int n) {
        count = 0;
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }
        nqueen(board, 0);
        return count;
    }

    public static void nqueen(char[][] board, int row) {
        int n = board.length;
        if (row == n) {
            count++;
            return;
        }
        for (int j = 0; j < n; j++) {
            if (isSafe(board, row, j)) {
                board[row][j] = 'Q';
                nqueen(board, row + 1);
                board[row][j] = '.';
            }
        }
    }
    public static boolean isSafe(char[][] board, int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q')
                return false;
        }
        for (int i = row, j = col;i >= 0 && j >= 0;i--, j--) {
            if (board[i][j] == 'Q')
            return false;
        }
        for (int i = row, j = col;i >= 0 && j < board.length;i--, j++) {
            if (board[i][j] == 'Q')
            return false;
        }
        
        return true;
    }
}
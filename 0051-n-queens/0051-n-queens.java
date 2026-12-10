
import java.util.*;

class Solution {

    private void solve(int col, char[][] board,
                       List<List<String>> ans,
                       boolean[] leftRow,
                       boolean[] upperDiagonal,
                       boolean[] lowerDiagonal,
                       int n) {

        if (col == n) {
            ans.add(construct(board));
            return;
        }

        for (int row = 0; row < n; row++) {

            if (leftRow[row] == false &&
                lowerDiagonal[row + col] == false &&
                upperDiagonal[n - 1 + col - row] == false) {

              
                board[row][col] = 'Q';

                leftRow[row] = true;
                lowerDiagonal[row + col] = true;
                upperDiagonal[n - 1 + col - row] = true;

                solve(col + 1, board, ans,
                      leftRow, upperDiagonal, lowerDiagonal, n);

              
                board[row][col] = '.';

                leftRow[row] = false;
                lowerDiagonal[row + col] = false;
                upperDiagonal[n - 1 + col - row] = false;
            }
        }
    }

    private List<String> construct(char[][] board) {

        List<String> res = new ArrayList<>();

        for (char[] row : board) {
            res.add(new String(row));
        }

        return res;
    }

    public List<List<String>> solveNQueens(int n) {

        List<List<String>> ans = new ArrayList<>();

        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        boolean[] leftRow = new boolean[n];

        boolean[] upperDiagonal = new boolean[2 * n - 1];

        boolean[] lowerDiagonal = new boolean[2 * n - 1];

        solve(0, board, ans, leftRow,
              upperDiagonal, lowerDiagonal, n);

        return ans;
    }
}

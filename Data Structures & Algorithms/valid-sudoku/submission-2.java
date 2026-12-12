class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character> rowSet = new HashSet<>();
        Set<Character> colSet = new HashSet<>();

        for (int i = 0; i < 9; i++) {
            rowSet = new HashSet<>();
            colSet = new HashSet<>();

            for (int j = 0; j < 9; j++) {
                if (rowSet.contains(board[i][j]) || colSet.contains(board[j][i])) {
                    return false;
                }
                if (board[i][j] != '.') {
                    rowSet.add(board[i][j]);
                }

                if (board[j][i] != '.') {
                    colSet.add(board[j][i]);
                }
                // rowSet.add(board[i][j]);
                // colSet.add(board[j][i]);
            }
        }

        // System.out.println("came here");

        for (int i = 0; i < 7; i += 3) {
            for (int j = 0; j < 7; j += 3) {
                rowSet = new HashSet<>();
                for (int m = i; m < i + 3; m++) {
                    for (int n = j; n < j + 3; n++) {
                        if (rowSet.contains(board[m][n])) {
                            return false;
                        }
                        if (board[m][n] == '.') {
                            continue;
                        }
                        rowSet.add(board[m][n]);
                    }
                }
            }
        }

        return true;
    }
}

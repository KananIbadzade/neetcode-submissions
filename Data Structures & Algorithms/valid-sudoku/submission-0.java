class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        
        // rows
        for (int j=0; j<n; j++) {
            HashMap<Character, Integer> map = new HashMap<>();
            for (int i=0; i<n; i++) {
                if (board[j][i] != '.') {

                if (map.containsKey(board[j][i])) {
                    return false;
                }
                map.put(board[j][i], i);
                }
            }
        }

        // colums
        for (int j=0; j<n; j++) {
            HashMap<Character, Integer> map = new HashMap<>();
            for (int i=0; i<n; i++) {
                if (board[i][j] != '.') {

                if (map.containsKey(board[i][j])) {
                    return false;
                }
                map.put(board[i][j], i);
                }
            }
        }

        // 3x3
        for (int boxrow =0; boxrow<3; boxrow++) {
            for (int boxcol=0; boxcol<3; boxcol++) {
                HashMap<Character, Integer> map = new HashMap<>();
                for (int i=0; i<3; i++) {
                    for (int j=0; j<3; j++) {
                        int row = boxrow * 3 + i;
                        int col = boxcol * 3 + j;

                        if (board[row][col] != '.') {

                        if (map.containsKey(board[row][col])) {
                            return false;
                        }
                        map.put(board[row][col], row);

                        }

                    }
                }
            }
        }

        return true;
    }
}

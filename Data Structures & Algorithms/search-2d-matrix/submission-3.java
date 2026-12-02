class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;            // rows
        if (n == 0) return false;
        int m = matrix[0].length;         // cols
        if (m == 0) return false;

        if (target < matrix[0][0]) return false;
        if (target > matrix[n-1][m-1]) return false;

        int row = -1;
        for (int i = 0; i < n; i++) {
            if (matrix[i][0] <= target && target <= matrix[i][m-1]) {
                row = i;
                break;
            }
        }
        if (row == -1) return false;

        int l = 0, r = m - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            int val = matrix[row][mid];
            if (val == target) return true;
            if (val < target) l = mid + 1;
            else r = mid - 1;
        }
        return false;
    }
}

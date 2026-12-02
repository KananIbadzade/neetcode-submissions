class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int colm = matrix[0].length;

        // 1st binary tree components
        int start=0;
        int end = rows -1;

        while (start<=end) {
            int row = (start + end) / 2;
            if (target > matrix[row][colm-1]) {
                start = row + 1;
            } else if (target < matrix[row][0]) {
                end = row -1;
            } else {
                break;
            }
        }

        if (!(start<=end)) return false;

        // 2st binary tree components
        int l=0;
        int r=colm-1;
        int row = (start+end)/2;

        while (l<=r) {
            int mid = (l+r)/2;

            if (target > matrix[row][mid]) {
                l = mid +1;
            } else if (target < matrix[row][mid]) {
                r = mid -1;
            } else {
                return true;
            }
        }

        return false;
    }
}

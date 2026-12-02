class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        // length of arrays and array
        int rows = matrix.length;
        int cols = matrix[0].length;

        // 1. binary search start point
        int start = 0; 
        int end = rows -1;

        while (start <= end) {
            int row = (start + end) / 2;

            if (target > matrix[row][cols-1]) {
                start = row +1;
            } else if (target < matrix[row][0]) {
                end = row -1;
            } else {
                break;
            }
        }
        // This checks if the first loop finished WITHOUT a 'break'
        //CASES: target < matrix[0][0] or target > matrix[rows-1][cols-1]
        if (!(start<=end)) {
            return false; // If so, target is definitely not in the matrix. 
        }

        int row = (start + end) / 2;
        int l = 0; 
        int r= cols - 1;

        // Binary search of the row that target is
        while (l<=r) {
            int med = (l + r) / 2;

            if (target > matrix[row][med]) {
                l = med +1;
            } else if (target < matrix[row][med]) {
                r = med -1;
            } else {
                return true;
            }
        }

        return false;
    }
}

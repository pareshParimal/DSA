class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int start = 0;
        int m = matrix.length;
        int n = matrix[0].length;
        int end = m * n - 1;
        int mid;
        int row, col;
        while (start <= end) {
            mid = start + (end - start) / 2;
            row = mid / n;
            col = mid % n;
            if (matrix[row][col] == target) {
                return true;
            }
            if (matrix[row][col] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return false;
    }
}

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
                int left = 0;
        int right = matrix[0].length * matrix.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            int row = mid / matrix[0].length;
            int col = mid % matrix[0].length;

            int current_element = matrix[row][col];

            if (current_element == target) {
                return true;
            } else if (current_element > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }

        }

        return false;
    }
}

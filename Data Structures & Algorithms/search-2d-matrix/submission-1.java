class Solution {
    public boolean isElementPresent(int[] row, int target) {
        int low = 0;
        int high = row.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (row[mid] == target) {
                return true;
            }

            else if (row[mid] < target) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        return false;
    }
    public boolean searchMatrix(int[][] matrix, int target) {
        for (int i = 0; i < matrix.length; i++) {
            int[] row = matrix[i];

            if (isElementPresent(row, target)) {
                return true;
            }
        }

        return false;
    }
}

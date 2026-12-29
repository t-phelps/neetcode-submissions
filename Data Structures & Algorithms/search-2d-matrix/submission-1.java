class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int lo = 0;
        int hi = matrix.length * matrix[0].length - 1;
        while(lo <= hi) {
            int mid = lo + (int) Math.floor((hi - lo) / 2);

            int row = mid / matrix[0].length;
            int col = mid % matrix[0].length;

            if(target == matrix[row][col]) {
                return true;
            } else if (target > matrix[row][col]) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return false;
    }
}

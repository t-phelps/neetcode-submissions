class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int[] nums = Arrays.stream(matrix).flatMapToInt(Arrays::stream).toArray();
        int lo = 0;
        int hi = nums.length - 1;

        while(lo <= hi) {
            int mid = lo + (int) Math.floor((hi - lo) / 2);
            if(target == nums[mid]) {
                return true;
            }

            if(target > nums[mid]) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return false;
    }
}

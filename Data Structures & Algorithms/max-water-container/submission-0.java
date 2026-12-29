class Solution {
    public int maxArea(int[] heights) {
if (heights == null || heights.length == 0) {
            return 0;
        }

        int left = 0;
        int right = heights.length - 1;
        int maxArea = 0;
        while(left < right) {
            int minHeight = Math.min(heights[left], heights[right]);
            int area = minHeight * (right - left);

            if(heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }

            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}

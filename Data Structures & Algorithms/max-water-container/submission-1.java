class Solution {
    public int maxArea(int[] heights) {
        
        int max = 0;
        int left = 0;
        int right = heights.length - 1;
        while(left < right) {
            int area = Math.min(heights[left], heights[right]) * (right - left);
            if(heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
            max = Math.max(max, area);
        }
        return max;
    }
}

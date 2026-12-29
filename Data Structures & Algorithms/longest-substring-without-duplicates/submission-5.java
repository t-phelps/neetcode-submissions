class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] freq = new int[128];
        int maxLen = 0;
        int left = 0;
        for(int right = 0; right < s.length(); right++) {
            while(left < right && freq[s.charAt(right)] != 0) {
                freq[s.charAt(left)]--;
                left++;
            }
            freq[s.charAt(right)]++;
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}

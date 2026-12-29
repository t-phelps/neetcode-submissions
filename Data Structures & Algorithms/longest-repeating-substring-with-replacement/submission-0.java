class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int mostFrequent = 0;

        int maxLen = 0;
        int left = 0;
        for(int right = 0; right < s.length(); right++) {
          int idx = s.charAt(right) - 'A';
          freq[idx]++;
          mostFrequent = Math.max(mostFrequent, freq[idx]);
          while((right - left + 1) - mostFrequent > k) {
            freq[s.charAt(left) - 'A']--;
            left++;
          }
          

          maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}

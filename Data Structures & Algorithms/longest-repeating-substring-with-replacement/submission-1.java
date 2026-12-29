class Solution {
    public int characterReplacement(String s, int k) {
      int[] freq = new int[26];

      int maxWindow = 0;
      int maxFreq = 0;
      int left = 0;
      for(int right = 0; right < s.length(); right++) {
        int idx = s.charAt(right) - 'A';
        freq[idx]++;
        maxFreq = Math.max(maxFreq, freq[idx]);

        if((right - left + 1) - maxFreq > k) {
          freq[s.charAt(left) - 'A']--;
          left++;
        }
        maxWindow = Math.max(maxWindow, right - left + 1);
      }
      return maxWindow;
    }
}

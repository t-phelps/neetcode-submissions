class Solution {
    public boolean checkInclusion(String s1, String s2) {
      if(s2.length() < s1.length()) return false;

      int[] freq = new int[26];
      for(int i = 0; i < s1.length(); i++) {
        freq[s1.charAt(i) - 'a']++;
      }
      int[] freq2 = new int[26];

      int fixedWindow = s1.length();
      for(int right = 0; right < s2.length(); right++) {
        freq2[s2.charAt(right) - 'a']++;

        if(right >= fixedWindow) {
          freq2[s2.charAt(right - fixedWindow) - 'a']--;
        }

        if(Arrays.equals(freq, freq2)) {
          return true;
        }

      }
      return false;
    }
}

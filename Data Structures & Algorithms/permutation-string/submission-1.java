class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s2.length() < s1.length()) return false;

        int[] freq = new int[26];
        for(int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
        }

        int[] freq2 = new int[26];
        int right = 0;
        while(right < s1.length()) {
            freq2[s2.charAt(right) - 'a']++;
            right++;
        }
        // early check for n = s1 elements of s2 being equal
        if(Arrays.equals(freq, freq2)) return true;

        // not equal, so now must check rest of arr
        int left = 0;
        while(right < s2.length()) {
                freq2[s2.charAt(left) - 'a']--;
                left++;


            freq2[s2.charAt(right) - 'a']++;
            right++;
            if(Arrays.equals(freq, freq2)) return true;
        }
        return false;
    }
}

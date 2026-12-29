class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> seen = new HashMap<>();
        int left = 0;
        int maxSize = 0;
        for(int right = 0; right < s.length(); right++) {
            char curr = s.charAt(right);
            while(seen.containsKey(curr)) {
                seen.remove(s.charAt(left));
                left++;
            }

            seen.put(curr, 1);
            maxSize = Math.max(maxSize, right - left + 1);
        }
        return maxSize;
    }
}

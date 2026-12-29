class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String, List<String>> map = new HashMap<>();
        for(String str: strs) {
            int[] freq = new int[26];
            for(int i = 0; i < str.length(); i++) {
                int idx = str.charAt(i) - 'a';
                freq[idx]++;
            }
            String key = Arrays.toString(freq);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }
}

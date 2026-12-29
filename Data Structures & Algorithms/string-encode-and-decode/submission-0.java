class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str: strs) {
            int len = str.length();
            sb.append(String.valueOf(len)).append('#').append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        if (str.isEmpty()) return new ArrayList<>();
        List<String> result = new ArrayList<>();

        StringBuilder stringBuilder = new StringBuilder();
        for (int right = 0; right < str.length(); right++) {
            while(str.charAt(right) != '#') {
                stringBuilder.append(str.charAt(right));
                right++;
            }

            int len = Integer.parseInt(stringBuilder.toString());
            int offset = right + 1;
            result.add(str.substring(offset, offset + len));
            stringBuilder.setLength(0);
            right += len;
        }
        return result;
    }
}
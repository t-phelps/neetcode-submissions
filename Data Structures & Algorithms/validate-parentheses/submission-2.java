class Solution {
    public boolean isValid(String s) {
        if(s.length() % 2 != 0) return false;

        Map<Character, Character> map = Map.of(
            '(', ')',
            '[', ']',
            '{', '}'
        );
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for(int i = 0; i < s.length(); i++) {
          char curr = s.charAt(i);
          if(map.containsKey(curr)) {
            stack.push(map.get(curr));
          } else if (stack.isEmpty() || !stack.pop().equals(curr)){
            return false;
          }
        }

        return stack.isEmpty();
    }
}
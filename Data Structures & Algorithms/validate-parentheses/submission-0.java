class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> map = Map.of(
            '(', ')',
            '[', ']',
            '{', '}'
        );
        Stack<Character> stack = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
          char curr = s.charAt(i);
          if(map.containsKey(curr)) {
            stack.push(curr);
          } else {
            if(stack.isEmpty() || map.get(stack.peek()) != curr) {
              return false;
            }
            stack.pop();
          }
        }

        return stack.isEmpty();
    }
}
class Solution {
    public int evalRPN(String[] tokens) {
        Deque<String> stack = new ArrayDeque<>();
        Set<String> operators = Set.of("+", "-", "*", "/");

        for(int i = 0; i < tokens.length; i++) {
            if(!operators.contains(tokens[i])) {
                stack.push(tokens[i]);
            }

            if(operators.contains(tokens[i])) {
                int b = Integer.parseInt(stack.pop());
                int a = Integer.parseInt(stack.pop());
                String operator = tokens[i];
                int result = switch(operator) {
                    case "+" -> a + b;
                    case "-" -> a - b;
                    case "/" -> a / b;
                    case "*" -> a * b;
                    default -> throw new IllegalArgumentException("Invalid Operator");
                };
                stack.push(String.valueOf(result));
            }
        }
        return Integer.parseInt(stack.pop());
    }
}

class Solution {
    public int[] replaceElements(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i = arr.length - 1; i >= 0; i--) {
            if(i == arr.length - 1) {
                stack.push(arr[i]);
                arr[i] = -1;
                continue;
            }

            if(arr[i] > stack.peek()) {
                int temp = stack.pop();
                stack.push(arr[i]);
                arr[i] = temp;
            } else {
                arr[i] = stack.peek();
            }
        }
        return arr;
    }
}
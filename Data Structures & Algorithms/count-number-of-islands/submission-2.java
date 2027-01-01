class Solution {
    public int numIslands(char[][] grid) {
        
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        int count = 0;

        for(int row = 0; row < grid.length; row++) {
            for(int col = 0; col < grid[row].length; col++) {

                if(grid[row][col] == '1') {
                    Deque<int[]> stack = new ArrayDeque<>();
                    stack.push(new int[]{row, col});
                    // mark visited
                    grid[row][col] = '2';
                    while(!stack.isEmpty()) {
                        // pop our node
                        int[] curr = stack.pop();
                        int r = curr[0];
                        int c = curr[1];
                        
                        // check neighbors for 1s
                        for(int i = 0; i < 4; i++) {
                            int newRow = r + dr[i];
                            int newCol = c + dc[i];
                            if(inbounds(newRow, newCol, grid.length, grid[row].length) && grid[newRow][newCol] == '1') {
                                grid[newRow][newCol] = '2';
                                stack.push(new int[]{newRow, newCol});
                            }
                        }
                        
                    }

                    count++;
                }
            }
        }
        return count;
    }

    private static boolean inbounds(int newRow, int newCol, int height, int len) {
        return newRow >= 0 && newRow < height && newCol >= 0 && newCol < len;
    }
}

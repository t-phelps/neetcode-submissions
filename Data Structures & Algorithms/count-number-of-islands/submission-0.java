class Solution {
    public int numIslands(char[][] grid) {
        Deque<int[]> stack = new ArrayDeque<>();
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        int islandCount = 0;

        for(int row = 0; row < grid.length; row++) {
            for(int col = 0; col < grid[0].length; col++) {
                if(grid[row][col] == '1') {
                    // dfs on a hit
                    stack.push(new int[]{row, col});
                    grid[row][col] = '2'; // seen
                    while(!stack.isEmpty()) {
                        int[] curr = stack.pop();
                        int r = curr[0];
                        int c = curr[1];

                        for(int i = 0; i < 4; i++) {
                            int newRow = r + dr[i];
                            int newCol = c + dc[i];
                            if(newRow >= 0 && newRow < grid.length &&
                               newCol >= 0 && newCol < grid[0].length &&
                               grid[newRow][newCol] == '1') {
                                stack.push(new int[]{newRow, newCol});
                                grid[newRow][newCol] = '2';
                            }
                        }

                    }
                    islandCount++;
                }
            }
        }
        return islandCount;
    }
}

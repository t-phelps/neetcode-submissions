class Solution {
    public static boolean isInbounds(int newRow, int boardLen, int newCol, int colLen, boolean[][] visited) {
        return newRow >= 0 && newRow < boardLen &&
                newCol >= 0 && newCol < colLen &&
                !visited[newRow][newCol];
    }
    public void solve(char[][] board) {
        boolean[][] visited = new boolean[board.length][board[0].length];
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for(int row = 0; row < board.length; row++) {
            for(int col = 0; col < board[0].length; col++) {
                if (board[row][col] != 'O' || visited[row][col]) {
                    continue;
                }
                List<int[]> cords = new ArrayList<>();
                Deque<int[]> stack = new ArrayDeque<>();
                stack.push(new int[]{row, col});
                visited[row][col] = true;
                cords.add(new int[]{row, col});

                while(!stack.isEmpty()) {
                    int[] curr = stack.pop();
                    int r = curr[0];
                    int c = curr[1];

                    for (int i = 0; i < 4; i++) {
                        int newRow = r + dr[i];
                        int newCol = c + dc[i];

                        if (!isInbounds(newRow, board.length, newCol, board[0].length, visited)) {
                            continue;
                        }

                        if (board[newRow][newCol] != 'O') {
                            continue;
                        }

                        visited[newRow][newCol] = true;
                        stack.push(new int[]{newRow, newCol});
                        cords.add(new int[]{newRow, newCol});
                    }
                }

                boolean border = false;
                for (int[] cord: cords) {
                    int ro = cord[0];
                    int co = cord[1];

                    if (!(ro > 0 && ro < board.length - 1 && co > 0 && co < board[0].length - 1)) {
                        border = true;
                        break;
                    }
                }

                if (border) continue;

                cords.forEach(cord -> {
                    board[cord[0]][cord[1]] = 'X';
                });
            }
        }
    }
}

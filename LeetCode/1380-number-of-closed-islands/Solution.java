class Solution {
   static class Pair {
        int row;
        int col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    public int closedIsland(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            if (grid[r][0] == 0 && !visited[r][0]) {
                floodLand(grid, visited, r, 0);
            }
            if (grid[r][cols - 1] == 0 && !visited[r][cols - 1]) {
                floodLand(grid, visited, r, cols - 1);
            }
        }
        for (int c = 0; c < cols; c++) {
            if (grid[0][c] == 0 && !visited[0][c]) {
                floodLand(grid, visited, 0, c);
            }
            if (grid[rows - 1][c] == 0 && !visited[rows - 1][c]) {
                floodLand(grid, visited, rows - 1, c);
            }
        }

        int closedIslands = 0;
        for (int r = 1; r < rows - 1; r++) {
            for (int c = 1; c < cols - 1; c++) {
                if (grid[r][c] == 0 && !visited[r][c]) {
                    closedIslands++;
                    floodLand(grid, visited, r, c);
                }
            }
        }

        return closedIslands;
    }

    private void floodLand(int[][] grid, boolean[][] visited, int startRow, int startCol) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<Pair> queue = new ArrayDeque<>();

        visited[startRow][startCol] = true;
        queue.offer(new Pair(startRow, startCol));

        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            Pair current = queue.poll();

            for (int dir = 0; dir < 4; dir++) {
                int nextRow = current.row + dRow[dir];
                int nextCol = current.col + dCol[dir];

                if (nextRow >= 0 && nextRow < rows && nextCol >= 0 && nextCol < cols
                        && grid[nextRow][nextCol] == 0 && !visited[nextRow][nextCol]) {
                    visited[nextRow][nextCol] = true;
                    queue.offer(new Pair(nextRow, nextCol));
                }
            }
        }
        
    }
}
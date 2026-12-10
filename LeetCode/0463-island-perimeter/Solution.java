class Solution {
    
       static class Pair {
        int row;
        int col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    public int islandPerimeter(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    return computePerimeter(grid, visited, r, c);
                }
            }
        }

        return 0;
    }

    private int computePerimeter(int[][] grid, boolean[][] visited, int startRow, int startCol) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<Pair> queue = new ArrayDeque<>();

        visited[startRow][startCol] = true;
        queue.offer(new Pair(startRow, startCol));

        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};
        int perimeter = 0;

        while (!queue.isEmpty()) {
            Pair current = queue.poll();

            for (int dir = 0; dir < 4; dir++) {
                int nextRow = current.row + dRow[dir];
                int nextCol = current.col + dCol[dir];

                if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols
                        || grid[nextRow][nextCol] == 0) {
                    perimeter++;
                } else if (!visited[nextRow][nextCol]) {
                    visited[nextRow][nextCol] = true;
                    queue.offer(new Pair(nextRow, nextCol));
                }
            }
        }

        return perimeter; 
    }
}
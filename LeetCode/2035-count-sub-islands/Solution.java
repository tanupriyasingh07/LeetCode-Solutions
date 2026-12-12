class Solution {
    static class Pair {
        int row;
        int col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int rows = grid2.length;
        int cols = grid2[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int subIslandCount = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid2[r][c] == 1 && !visited[r][c]) {
                    if (isSubIsland(grid1, grid2, visited, r, c)) {
                        subIslandCount++;
                    }
                }
            }
        }

        return subIslandCount;
    }

    private boolean isSubIsland(int[][] grid1, int[][] grid2, boolean[][] visited, int startRow, int startCol) {
        int rows = grid2.length;
        int cols = grid2[0].length;
        Queue<Pair> queue = new ArrayDeque<>();

        visited[startRow][startCol] = true;
        queue.offer(new Pair(startRow, startCol));

        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};
        boolean validSubIsland = true;

        while (!queue.isEmpty()) {
            Pair current = queue.poll();

            if (grid1[current.row][current.col] == 0) {
                validSubIsland = false;
            }

            for (int dir = 0; dir < 4; dir++) {
                int nextRow = current.row + dRow[dir];
                int nextCol = current.col + dCol[dir];

                if (nextRow >= 0 && nextRow < rows && nextCol >= 0 && nextCol < cols
                        && grid2[nextRow][nextCol] == 1 && !visited[nextRow][nextCol]) {
                    visited[nextRow][nextCol] = true;
                    queue.offer(new Pair(nextRow, nextCol));
                }
            }
        }

        return validSubIsland;
    }
}
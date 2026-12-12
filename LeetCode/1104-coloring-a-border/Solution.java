class Solution {
    static class Pair {
        int row;
        int col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
    public int[][] colorBorder(int[][] grid, int row, int col, int color) {
        int originalColor = grid[row][col];
        if (originalColor == color) {
            return grid;
        }

        List<Pair> borderCells = findComponentBorders(grid, row, col, originalColor);
        for (Pair cell : borderCells) {
            grid[cell.row][cell.col] = color;
        }

        return grid;
    }

    private List<Pair> findComponentBorders(int[][] grid, int startRow, int startCol, int originalColor) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        Queue<Pair> queue = new ArrayDeque<>();
        List<Pair> borderCells = new ArrayList<>();

        visited[startRow][startCol] = true;
        queue.offer(new Pair(startRow, startCol));

        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            Pair current = queue.poll();
            boolean isBorder = false;

            for (int dir = 0; dir < 4; dir++) {
                int nextRow = current.row + dRow[dir];
                int nextCol = current.col + dCol[dir];

                if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols
                        || grid[nextRow][nextCol] != originalColor) {
                    isBorder = true;
                } else if (!visited[nextRow][nextCol]) {
                    visited[nextRow][nextCol] = true;
                    queue.offer(new Pair(nextRow, nextCol));
                }
            }

            if (isBorder) {
                borderCells.add(current);
            }
        }

        return borderCells;
    }
}
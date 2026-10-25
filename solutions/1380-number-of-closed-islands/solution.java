class Solution {
    boolean[][] visited;
    int rows, cols;

    private boolean dfs(int[][] grid, int i, int j) {
        if (i < 0 || j < 0 || i >= rows || j >= cols) {
            return false;
        }

        if (grid[i][j] == 1 || visited[i][j]) {
            return true;
        }

        visited[i][j] = true;

        boolean top = dfs(grid, i - 1, j);
        boolean bottom = dfs(grid, i + 1, j);
        boolean left = dfs(grid, i, j - 1);
        boolean right = dfs(grid, i, j + 1);

        return top && bottom && left && right;
    }

    public int closedIsland(int[][] grid) {
        rows = grid.length;
        cols = grid[0].length;
        int count = 0;
        visited = new boolean[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if(!visited[i][j] && grid[i][j]==0) {
                    if(dfs(grid, i, j)) {
                        count++;
                    }
                }
            }
        }

        return count;
    }
}

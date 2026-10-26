class Solution {
    boolean[][] visited;
    int rows, cols;
        
    public long dfs(int grid[][], int i, int j) {
        if (i < 0 || j < 0 || i >= rows || j >= cols || visited[i][j] || grid[i][j] == 0) {
            return 0;
        }

        visited[i][j] = true;
        long sum = grid[i][j];

        sum += dfs(grid, i - 1, j);
        sum += dfs(grid, i + 1, j);
        sum += dfs(grid, i, j - 1);
        sum += dfs(grid, i, j + 1);

        return sum;
    }

    public int countIslands(int[][] grid, int k) {
        rows = grid.length;
        cols = grid[0].length;
        visited = new boolean[rows][cols];
        int res = 0;
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (!visited[i][j] && grid[i][j] != 0) {            
                    long islandSum = dfs(grid, i, j);
                    if(islandSum%k==0) {
                        res++;
                    }
                }
            }
        }
        return res;    
    }
}

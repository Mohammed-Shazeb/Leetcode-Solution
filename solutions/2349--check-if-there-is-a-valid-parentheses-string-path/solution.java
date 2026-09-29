class Solution {
    Boolean[][][] dp;

    public boolean solve(char[][] grid, int row, int col, int balance) {
        if(grid[row][col] == '(') {
            balance++;
        } else {
            balance--;
        }
        if (balance < 0) {
            return false;
        }

        if (row == grid.length - 1 && col == grid[0].length - 1) {
            if (balance == 0) {
                return true;
            } else {
                return false;
            }
        }
        if(dp[row][col][balance] != null) {
            return dp[row][col][balance];
        }

        return dp[row][col][balance] = (col + 1 < grid[0].length && solve(grid, row, col+1, balance) || row + 1 < grid.length && solve(grid, row+1, col, balance));
        
    }
    public boolean hasValidPath(char[][] grid) {
        dp = new Boolean[grid.length][grid[0].length][grid.length + grid[0].length];
        return solve(grid, 0, 0, 0);
    }
}

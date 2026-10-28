class Solution {
    public int minCost(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        BitSet[][] dp = new BitSet[m][n];

        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                dp[i][j] = new BitSet(1024);

        dp[0][0].set(grid[0][0]);

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) continue;

                for (int x = 0; x < 1024; x++) {
                    if ((i > 0 && dp[i - 1][j].get(x)) || (j > 0 && dp[i][j - 1].get(x))) {
                        dp[i][j].set(x ^ grid[i][j]);
                    }
                }
            }
        }

        for (int x = 0; x < 1024; x++)
            if (dp[m - 1][n - 1].get(x))
                return x;

        return -1;
    }
}

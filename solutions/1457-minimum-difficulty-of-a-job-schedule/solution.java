class Solution {
    int[][] dp;

    public int minDifficulty(int[] jobDifficulty, int d) {
        int n = jobDifficulty.length;

        if (n < d)
            return -1;
        dp = new int[n + 1][d + 1];

        // Base case: d = 1
        for (int i = n - 1; i >= 0; i--) {
            dp[i][1] = Math.max(jobDifficulty[i], dp[i + 1][1]);
        }

        // d = 2 to d
        for (int days = 2; days <= d; days++) {
            for (int i = 0; i <= n - days; i++) {
                int max = 0;
                dp[i][days] = Integer.MAX_VALUE;

                for (int j = i; j <= n - days; j++) {
                    max = Math.max(max, jobDifficulty[j]);
                    dp[i][days] = Math.min(dp[i][days], max + dp[j + 1][days - 1]);
                }
            }
        }
        return dp[0][d];
    }
}

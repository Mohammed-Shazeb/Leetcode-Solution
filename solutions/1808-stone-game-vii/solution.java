class Solution {
    int sum(int[] arr, int i, int j) {
        int s = 0;
        for (int k = i; k <= j; k++) {
            s += arr[k];
        }
        return s;
    }

    public int stoneGameVII(int[] stones) {
        int n = stones.length;
        int[][] dp = new int[n][n];

        for (int i = n - 2; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                int left = sum(stones, i + 1, j) - dp[i + 1][j];
                int right = sum(stones, i, j - 1) - dp[i][j - 1];

                dp[i][j] = Math.max(left, right);
            }
        }

        return dp[0][n - 1];
    }
}

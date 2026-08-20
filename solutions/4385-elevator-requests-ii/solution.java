class Solution {

    public long elevatorRequests(int n, int start, int[] requests) {

        Arrays.sort(requests);

        int m = requests.length;

        long[][][] dp = new long[m][m][2];

        // Base case:
        // First request is being fulfilled.
        // During the journey, all m requests are still unfulfilled.
        for (int i = 0; i < m; i++) {
            long dist = Math.abs(requests[i] - start);

            dp[i][i][0] = dist * m;
            dp[i][i][1] = dist * m;
        }

        for (int len = 1; len < m; len++) {

            for (int i = 0; i + len < m; i++) {

                int j = i + len;

                // End at requests[i]
                dp[i][j][0] = Math.min(
                    dp[i + 1][j][0] + (long)(m - len) * (requests[i + 1] - requests[i]),

                    dp[i + 1][j][1] + (long)(m - len) * (requests[j] - requests[i])
                );

                // End at requests[j]
                dp[i][j][1] = Math.min(
                    dp[i][j - 1][0] + (long)(m - len) * (requests[j] - requests[i]),

                    dp[i][j - 1][1] + (long)(m - len) * (requests[j] - requests[j - 1])
                );
            }
        }

        return Math.min(dp[0][m - 1][0], dp[0][m - 1][1]);
    }
}

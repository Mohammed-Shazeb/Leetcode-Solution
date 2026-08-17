class Solution {
    int dp[][];
    int prefix[];
    public int matrixChainOrder(int arr[], int i, int j) {
        if (i == j) {
            return 0;
        }
        if(dp[i][j] != -1) return dp[i][j];

        int maxScore = Integer.MIN_VALUE;

        for (int k = i; k <= j - 1; k++) {
            // int count = matrixChainOrder(arr, i, k) + matrixChainOrder(arr, k + 1, j) + arr[i - 1] * arr[k] * arr[j];
            int leftSum = 0;
            int rightSum = 0;

            leftSum = prefix[k+1] - prefix[i];
            rightSum = prefix[j+1] - prefix[k+1];
            
            int score;
            if(leftSum<rightSum) {
                score = matrixChainOrder(arr, i, k) + leftSum;
            }
            else if(leftSum>rightSum) {
                score = matrixChainOrder(arr, k+1, j) + rightSum;
            }
            else score = Math.max(matrixChainOrder(arr, i, k) + leftSum, matrixChainOrder(arr, k+1, j) + rightSum);
            
            maxScore = Math.max(maxScore, score);
        }
        return dp[i][j] = maxScore;
    }
    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;

        prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stoneValue[i];
        }


        dp = new int[n][n];

        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp.length; j++) {
                dp[i][j] = -1;
            }
        }
        
        return matrixChainOrder(stoneValue, 0, n-1);
    }
}

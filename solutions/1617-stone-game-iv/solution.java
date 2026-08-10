class Solution {
    boolean dp[];
    public boolean solve(int n) {
        if(n==0) return false;
        if(dp[n] != false) return dp[n];
        
        for(int i = 1; i*i <= n; i++) {
            int remaining = n-(i*i);

            if(!solve(remaining)) return dp[n] = true;
        }
        return false;
    }
    public boolean winnerSquareGame(int n) {
        dp = new boolean[n+1];
        Arrays.fill(dp, false);
        return solve(n);
    }
}

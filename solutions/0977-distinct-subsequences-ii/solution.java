class Solution {
    public int distinctSubseqII(String s) {
        int n = s.length();
        int MOD = 1_000_000_007;

        int dp[] = new int[26];

        long total = 0;
        long oldTotal;
        long newSubseq;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            int idx = c - 'a';

            oldTotal = total;
            newSubseq = (oldTotal + 1 - dp[idx] + MOD) % MOD;
            total = (total + newSubseq) % MOD;
            dp[idx] = (int)((dp[idx] + newSubseq) % MOD);
        }

        return (int) total;
    }
}

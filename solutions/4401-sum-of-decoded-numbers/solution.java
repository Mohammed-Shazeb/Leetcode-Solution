class Solution {
    static final long MOD = 1000000007;

    public int sumDecoded(long[] nums) {
        long ans = 0;

        for (int i = 0; i < nums.length; i++) {

            int width = (int) (nums[i] % 10);
            long d = nums[i] / 10;

            int digits = String.valueOf(d).length();

            long divisor = (long) Math.pow(10, digits - width);

            long x = d / divisor;  // first k digits
            long y = d % divisor;  // remaining digits

            ans = (ans + power(x, y)) % MOD;
        }

        return (int) ans;
    }

    public long power(long x, long y) {
        long result = 1;

        while (y > 0) {
            if (y % 2 == 1) {
                result = (result * x) % MOD;
            }

            x = (x * x) % MOD;
            y = y / 2;
        }

        return result;
    }
}

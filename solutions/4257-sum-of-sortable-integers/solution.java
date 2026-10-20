class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int ans = 0;

        // Iterate through all divisors up to sqrt(n)
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                if (isSortable(nums, n, i)) {
                    ans += i;
                }
                if (i * i != n) {
                    int oppositeDivisor = n / i;
                    if (isSortable(nums, n, oppositeDivisor)) {
                        ans += oppositeDivisor;
                    }
                }
            }
        }

        return ans;
    }

    private boolean isSortable(int[] nums, int n, int x) {
        int prev = Integer.MIN_VALUE;

        // Process array in blocks of size x
        for (int i = 0; i < n; i += x) {
            int cnt = 0;

            // Count adjacent drops within the current block
            for (int k = i; k + 1 < i + x; k++) {
                if (nums[k] > nums[k + 1]) {
                    cnt++;
                }
            }

            // Check wrap-around drop (last element > first element of block)
            if (nums[i + x - 1] > nums[i]) {
                cnt++;
            }

            // More than 1 drop means the block cannot be cyclically sorted
            if (cnt > 1) {
                return false;
            }

            // Find min and max of the current block
            int minm = Integer.MAX_VALUE;
            int maxm = Integer.MIN_VALUE;

            for (int k = i; k < i + x; k++) {
                minm = Math.min(minm, nums[k]);
                maxm = Math.max(maxm, nums[k]);
            }

            // Ensure the current block's min is >= previous block's max
            if (prev > minm) {
                return false;
            }

            prev = maxm;
        }

        return true;
    }
}

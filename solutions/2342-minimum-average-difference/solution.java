class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];

        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = nums[i] + prefix[i - 1];
        }

        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            long leftSum = prefix[i];
            long rightSum = prefix[n - 1] - prefix[i];

            long leftCount = i + 1;
            long rightCount = n - i - 1;

            long leftAvg = leftSum / leftCount;
            long rightAvg = (rightCount == 0) ? 0 : rightSum / rightCount;

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}

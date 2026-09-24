class Solution {
    public long maxValue(int[] nums) {

        int n = nums.length;

        long[] arr = new long[n];

        long evenSum = 0;
        long oddSum = 0;

        for (int i = 0; i < n; i++) {

            if (i % 2 == 0) {
                arr[i] = -2L * nums[i];
                evenSum += nums[i];
            } else {
                arr[i] = 2L * nums[i];
                oddSum += nums[i];
            }
        }

        long pulse = evenSum - oddSum;

        long[] even = new long[n];
        long[] odd = new long[n];

        even[0] = Long.MIN_VALUE;
        odd[0] = arr[0];

        long maxEvenSum = Long.MIN_VALUE;

        for (int i = 1; i < n; i++) {
            even[i] = odd[i - 1] + arr[i];
            odd[i] = arr[i];

            if (even[i - 1] != Long.MIN_VALUE) {
                odd[i] = Math.max(odd[i],even[i - 1] + arr[i]);
            }

            maxEvenSum = Math.max(maxEvenSum, even[i]);
        }

        return pulse + Math.max(0L, maxEvenSum);
    }
}

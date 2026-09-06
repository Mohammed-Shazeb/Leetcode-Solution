class Solution {
    public int countGoodRotations(int[] nums) {
        int n = nums.length;
        int count = 0;

        int[] res = new int[2 * n];

        for (int i = 0; i < 2 * n; i++) {
            res[i] = nums[i % n];
        }

        long[] prefix = new long[2 * n + 1];
        prefix[0] = res[0];

        for (int i = 1; i < 2 * n; i++) {
            prefix[i] = prefix[i-1] + res[i];
        }

        for (int i = 0; i < n; i++) {
            int mid = i + n / 2;
            int end = i + n;
            
            long firstHalfSum = prefix[mid] - prefix[i];
            long secondHalfSum = prefix[end] - prefix[mid];
            
            if (firstHalfSum > secondHalfSum) {
                count++;
            }
        }
        return count;
    }
}

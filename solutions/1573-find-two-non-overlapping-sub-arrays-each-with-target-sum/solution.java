class Solution {
    public int minSumOfLengths(int[] arr, int target) {

        int n = arr.length;
        int[] prefix = new int[n];
        Arrays.fill(prefix, Integer.MAX_VALUE);

        int left = 0;
        int sum = 0;
        int best = Integer.MAX_VALUE;

        for (int right = 0; right < n; right++) {
            sum += arr[right];

            while (sum > target) {
                sum -= arr[left++];
            }

            if (sum == target) {
                int len = right - left + 1;
                best = Math.min(best, len);
            }

            if (right + 1 < n) {
                prefix[right + 1] = best;
            }
        }
        int[] suffix = new int[n];
        Arrays.fill(suffix, Integer.MAX_VALUE);

        int right = n - 1;
        sum = 0;
        best = Integer.MAX_VALUE;

        for (left = n - 1; left >= 0; left--) {
            sum += arr[left];

            while (sum > target) {
                sum -= arr[right--];
            }

            if (sum == target) {
                int len = right - left + 1;
                best = Math.min(best, len);
            }

            suffix[left] = best;
        }
        
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (prefix[i] != Integer.MAX_VALUE && suffix[i] != Integer.MAX_VALUE) {
                min = Math.min(min, prefix[i] + suffix[i]);
            }
        }

        if (min == Integer.MAX_VALUE)
            return -1;
        return min;
    }
}

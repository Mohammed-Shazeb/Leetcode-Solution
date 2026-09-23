class Solution {
    public int minOperations(int[] nums, int x) {
        int n = nums.length;
        int totalSum = 0;

        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        int sumToFind = totalSum - x;

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {

            sum += nums[i];

            // Subarray from index 0 to i
            if (sum == sumToFind) {
                maxLen = i + 1;
            }

            // Find an earlier prefix sum
            if (map.containsKey(sum - sumToFind)) {
                int len = i - map.get(sum - sumToFind);
                maxLen = Math.max(maxLen, len);
            }

            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        if (maxLen == 0 && sumToFind != 0) {
            return -1;
        }


        return n - maxLen;
    }
}

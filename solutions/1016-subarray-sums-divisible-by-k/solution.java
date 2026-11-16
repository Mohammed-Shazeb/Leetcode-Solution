class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int[] freq = new int[k];
        freq[0] = 1;

        int prefixSum = 0;
        long count = 0;

        for (int num : nums) {
            prefixSum += num;

            int rem = ((prefixSum % k) + k) % k;

            count += freq[rem];
            freq[rem]++;
        }
        return (int)count;
    }
}

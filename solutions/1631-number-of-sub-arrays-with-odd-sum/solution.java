class Solution {
    static int MOD = 1_000_000_007;;
    public int numOfSubarrays(int[] arr) {
        int prefixSum = 0;
        int even = 1;
        int odd = 0;
        int count = 0;

        for (int num : arr) {
            prefixSum += num;

            if (prefixSum % 2 != 0) {
                count = (count+even)%MOD;
                odd++;
            } else {
                count = (count+odd)%MOD;
                even++;
            }
        }
        return count%MOD;
    }
}

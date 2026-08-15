class Solution {
    public int longestSubsequence(int[] nums) {
        int totalXor = 0;

        for(int n:nums) {
            totalXor ^= n;
        }
        int n = nums.length;
        if(totalXor !=0) return n;

        for (int x : nums) {
            if (x != 0) {
                return n - 1;
            }
        }
        return 0;
    }
}

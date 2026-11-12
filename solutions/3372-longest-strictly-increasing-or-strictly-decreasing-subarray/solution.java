class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int n = nums.length;

        int countleft = 1;
        int countright = 1;
        int maxlen = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i - 1] < nums[i]) {
                countleft++;
                countright = 1;
            }
            else if (nums[i - 1] > nums[i]) {
                countright++;
                countleft = 1;
            }
            else {
                countleft = 1;
                countright = 1;
            }

            maxlen = Math.max(maxlen, Math.max(countleft, countright));
        }
        return maxlen;
    }
}

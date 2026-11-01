class Solution {
    public int minMergedInteger(int[] nums) {
        int min = Integer.MAX_VALUE;

        for (int i = 1; i < nums.length; i += 2) {
            int curr = Integer.parseInt("" + nums[i - 1] + nums[i]);
            min = Math.min(min, curr);
        }

        return min;
    }
}

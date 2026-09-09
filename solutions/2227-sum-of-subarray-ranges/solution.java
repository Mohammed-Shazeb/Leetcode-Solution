class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        int n = nums.length;

        for(int i=0;i<n;i++) {
            int max = nums[i];
            int min = nums[i];

            for(int j=i;j<n;j++) {
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);

                ans += max-min;
            }
        }
        return ans;
    }
}

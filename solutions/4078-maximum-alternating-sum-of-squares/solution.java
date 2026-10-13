class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;

    
        for (int i = 0; i < n; i++) {
            if (nums[i] < 0) {
                nums[i] = -nums[i];
            }
        }


        Arrays.sort(nums);

        long sum = 0;
        int mid = n / 2;


        for (int i = 0; i < mid; i++) {
            sum += (long) nums[i] * nums[i];
        }

        for (int i = mid; i < n; i++) {
            sum -= (long) nums[i] * nums[i];
        }

        return -sum;
    }
}

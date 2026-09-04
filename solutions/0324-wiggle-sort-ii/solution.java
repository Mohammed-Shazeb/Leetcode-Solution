class Solution {
    public void wiggleSort(int[] nums) {
        // 0 < 1 > 2 < 3 > 4 < 5 > 6 < 7 > 8 < 9 > 10
        int n = nums.length;

        if (nums == null || n <= 1) {
            return;
        }

        int[] count = new int[5001];

        for (int num : nums) {
            count[num]++;
        }

        int odd = 1;
        int even = 0;

        // Fill odd positions first
        for (int i = count.length - 1; i >= 0; i--) {
            while (count[i] > 0) {
                if (odd < n) {
                    nums[odd] = i;
                    odd += 2;
                } else {
                    nums[even] = i;
                    even += 2;
                }

                count[i]--;
            }
        }

    }
}

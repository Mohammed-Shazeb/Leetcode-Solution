class Solution {
    public int countSpecialIntegers(int[] nums) {
        int n = nums.length;
        int ans = 0;

        Map<Integer, Integer> freq = new HashMap<>();

        for (int i = 0; i < n; i++) {
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }

        for (int i = 0; i < n; ) {
            int curr = nums[i];
            int count = 0;

            while (i < n && nums[i] == curr) {
                count++;
                i++;
            }

            if (count == freq.get(curr)) {
                ans++;
            }
        }

        return ans;
    }
}

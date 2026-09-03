class Solution {
    public boolean uniformArray(int[] nums1) {
        Arrays.sort(nums1);

        boolean hasOdd = false;
        boolean hasEven = false;

        for (int num : nums1) {
            if (num % 2 == 0) hasEven = true;
            else hasOdd = true;
        }

        if (!hasOdd || !hasEven) {
            return true;
        }

        if (nums1[0] % 2 == 0) {
            return false;
        }

        return true;
    }
}

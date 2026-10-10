class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        // [1,4,10,12]
        // [5,8,6,9]
        /*
            1-5=4  
            4-8=4
            10-6=4
            12-9=3
        */
        int n = nums1.length;

        int[] diff = new int[n];
        int maxDiff = 0;
        for (int i = 0; i < n; i++) {
            diff[i] = Math.abs(nums1[i] - nums2[i]);
            maxDiff = Math.max(maxDiff, diff[i]);
        }

        int[] countDiff = new int[maxDiff + 1];
        for (int d : diff) {
            countDiff[d]++;
        }

        long K = (long) k1 + k2;

        for (int i = maxDiff; i > 0 && K > 0; i--) {
            int countOpr = (int) Math.min(countDiff[i], K);

            countDiff[i]-=countOpr;
            countDiff[i - 1]+=countOpr;
            K-=countOpr;
        }

        long result = 0;
        for (long d = 1; d <= maxDiff; d++) {
            result += countDiff[(int) d] * d * d;
        }

        return result;
    }
}


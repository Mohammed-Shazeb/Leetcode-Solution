class Solution {
    public long[] getDistances(int[] arr) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        long[] ans = new long[arr.length];

        // Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            map.putIfAbsent(arr[i], new ArrayList<>());
            map.get(arr[i]).add(i);
        }

        for (List<Integer> list : map.values()) {
            calculate(list, ans);
        }

        return ans;
    }

    void calculate(List<Integer> list, long[] ans) {
        long totalSum = 0;

        for (int idx : list) {
            totalSum += idx;
        }

        long leftSum = 0;

        for (int k = 0; k < list.size(); k++) {
            int idx = list.get(k);

            int leftCount = k;
            int rightCount = list.size() - k - 1;

            long rightSum = totalSum - leftSum - idx;

            long leftDistance = (long) idx * leftCount - leftSum;
            long rightDistance = rightSum - (long) idx * rightCount;

            ans[idx] = leftDistance + rightDistance;

            leftSum += idx;
        }
    }
}

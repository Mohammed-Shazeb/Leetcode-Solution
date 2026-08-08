class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        Integer[] order = new Integer[queries.length];

        for (int i = 0; i < queries.length; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) -> Integer.compare(queries[a], queries[b]));

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(
                a[1] - a[0] + 1,
                b[1] - b[0] + 1
            )
        );

        int[] ans = new int[queries.length];
        Arrays.fill(ans, -1);

        int i = 0;

        for (int idx : order) {

            int q = queries[idx];

            // Add intervals that have started
            while (i < intervals.length && intervals[i][0] <= q) {
                pq.offer(intervals[i]);
                i++;
            }

            while (!pq.isEmpty() && pq.peek()[1] < q) {
                pq.poll();
            }

            // Smallest valid interval
            if (!pq.isEmpty()) {
                int[] interval = pq.peek();
                ans[idx] = interval[1] - interval[0] + 1;
            }
        }

        return ans;
    }
}

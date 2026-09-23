class Solution {
    public long countIntersectingIntervals(int[][] intervals) {

        int n = intervals.length;

        int[][] events = new int[2 * n][2];

        int k = 0;

        for (int[] interval : intervals) {
            events[k][0] = interval[0];
            events[k][1] = 1; // start
            k++;

            events[k][0] = interval[1];
            events[k][1] = -1; // end
            k++;
        }

        Arrays.sort(events, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }

            return Integer.compare(b[1], a[1]);
        });

        long active = 0;
        long ans = 0;

        for (int i = 0; i < 2 * n; i++) {

            if (events[i][1] == 1) {
                ans += active;
                active++;
            } else {
                active--;
            }
        }

        return ans;
    }
}

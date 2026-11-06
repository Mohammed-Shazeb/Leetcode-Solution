import java.util.*;

class Solution {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        Arrays.sort(logs, (a, b) -> Integer.compare(a[1], b[1]));

        int m = logs.length;
        int[] ans = new int[queries.length];

        Integer[] order = new Integer[queries.length];
        for (int k = 0; k < queries.length; k++) {
            order[k] = k;
        }

        Arrays.sort(order, (a, b) -> Integer.compare(queries[a], queries[b]));

        HashMap<Integer, Integer> mp = new HashMap<>();

        int i = 0;
        int j = 0;

        for (int k : order) {
            int start = queries[k] - x;
            int end = queries[k];

            // Right expand: time <= end
            while (j < m && logs[j][1] <= end) {
                int serverId = logs[j][0];
                mp.put(serverId, mp.getOrDefault(serverId, 0) + 1);
                j++;
            }

            // Left shrink: time < start
            while (i < j && logs[i][1] < start) {
                int serverId = logs[i][0];
                mp.put(serverId, mp.get(serverId) - 1);

                if (mp.get(serverId) == 0) {
                    mp.remove(serverId);
                }
                i++;
            }

            ans[k] = n - mp.size();
        }

        return ans;
    }
}

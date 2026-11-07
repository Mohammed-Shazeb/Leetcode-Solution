class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {
        int n = servers.length;
        int m = tasks.length;
        int[] ans = new int[m];

        // [weight, index]
        PriorityQueue<int[]> available = new PriorityQueue<>((a, b) -> {
                if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
                return Integer.compare(a[1], b[1]);
            }
        );

        // [freeTime, weight, index]
        PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> {
                if (a[0] != b[0]) return Long.compare(a[0], b[0]);
                if (a[1] != b[1]) return Long.compare(a[1], b[1]);
                return Long.compare(a[2], b[2]);
            }
        );

        for (int i = 0; i < n; i++) {
            available.offer(new int[]{servers[i], i});
        }

        long t = 0;

        for (int j = 0; j < m; j++) {
            t = Math.max(t, j);

            if (available.isEmpty()) {
                t = Math.max(t, busy.peek()[0]);
            }

            while (!busy.isEmpty() && busy.peek()[0] <= t) {
                long[] server = busy.poll();
                available.offer(new int[]{(int) server[1], (int) server[2]});
            }
            
            int[] server = available.poll();
            ans[j] = server[1];

            busy.offer(new long[]{t + tasks[j], server[0], server[1]});
        }

        return ans;
    }
}


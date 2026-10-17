class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        ArrayList<Integer>[] graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] dislike : dislikes) {
            int u = dislike[0];
            int v = dislike[1];

            graph[u].add(v);
            graph[v].add(u);
        }
        int[] color = new int[n+1];
        Arrays.fill(color, -1);

        Queue<Integer> q = new LinkedList<>();

        for (int i=1; i<=n; i++) {
            if (color[i] != -1) continue;

            q.add(i);
            color[i] = 0;

            while (!q.isEmpty()) {
                int curr = q.remove();

                for (int j=0; j<graph[curr].size(); j++) {
                    int dest = graph[curr].get(j);

                    if (color[dest] == -1) {
                        color[dest] = 1 - color[curr];
                        q.add(dest);
                    } else if (color[dest] == color[curr]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}

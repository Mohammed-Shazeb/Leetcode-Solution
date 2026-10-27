class Solution {
    ArrayList<ArrayList<Integer>> graph;
    
    int dfs(int node, int parent, List<Boolean> hasApple) {
        int time = 0;

        for (int child : graph.get(node)) {
            if (child == parent) continue;

            int timeFromChild = dfs(child, node, hasApple);

            if (timeFromChild > 0 || hasApple.get(child)) {
                time += 2 + timeFromChild;
            }
        }

        return time;
    }

    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
        graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        return dfs(0, -1, hasApple);
    }
}

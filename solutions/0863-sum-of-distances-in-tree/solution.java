class Solution {
    private List<List<Integer>> graph;
    private int[] subtree;
    private int n;
    private int sum;

    // count of subtrees and calculate root's total distance
    private int dfs(int node, int parent, int distance) {
        int count = 1;
        sum += distance;

        for (int child : graph.get(node)) {
            if (child != parent) {
                count += dfs(child, node, distance + 1);
            }
        }
        subtree[node] = count;
        return count;
    }

    // Calculate distance sum for every other node
    private void calculate(int node, int parent, int[] answer) {
        for (int child : graph.get(node)) {
            if (child != parent) {
                int countChildNode = subtree[child];
                answer[child] = answer[node] - 2*countChildNode + n;
                calculate(child, node, answer);
            }
        }
    }

    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        this.n = n;
        graph = new ArrayList<>();
        subtree = new int[n];

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        sum = 0;
        dfs(0, -1, 0);

        int[] answer = new int[n];
        answer[0] = sum;

        calculate(0, -1, answer);

        return answer;
    }
}

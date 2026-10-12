class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        ArrayList<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph[i].addAll(rooms.get(i));
        }

        boolean[] visited = new boolean[n];
        dfs(graph, 0, visited);

        for (int i = 0; i < n; i++) {
            if (!visited[i]) return false;
        }
        return true;
    }

    private void dfs(ArrayList<Integer>[] graph, int src, boolean[] visited) {
        visited[src] = true;

        for (int nbr : graph[src]) {
            if (!visited[nbr]) {
                dfs(graph, nbr, visited);
            }
        }
    }
}

class Solution {
    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        ArrayList<Integer>[] graph = new ArrayList[26];

        for (int i = 0; i < 26; i++) graph[i] = new ArrayList<>();

        for (int i = 0; i < s1.length(); i++) {
            int u = s1.charAt(i) - 'a';
            int v = s2.charAt(i) - 'a';

            graph[u].add(v);
            graph[v].add(u);
        }
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < baseStr.length(); i++) {
            int ch = baseStr.charAt(i) - 'a';
            boolean[] vis = new boolean[26];

            int min = dfs(ch, graph, vis);
            sb.append((char)(min + 'a'));
        }
        return sb.toString();
    }

    private int dfs(int node, ArrayList<Integer>[] graph, boolean[] vis) {
        vis[node] = true;
        int min = node;

        for (int neighbor : graph[node]) {
            if (!vis[neighbor]) {
                min = Math.min(min, dfs(neighbor, graph, vis));
            }
        }
        return min;
    }
}

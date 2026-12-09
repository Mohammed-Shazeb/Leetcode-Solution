class Solution {
    int[] ans;

    public int[] countSubTrees(int n, int[][] edges, String labels) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        ans = new int[n];
        dfs(0, -1, graph, labels);
        return ans;
    }

    private int[] dfs(int node, int parent, List<List<Integer>> graph, String labels) {
        int[] freq = new int[26];

        freq[labels.charAt(node) - 'a']++;

        for(int nei: graph.get(node)) {
            if(nei==parent) continue;

            int childFreq[] = dfs(nei, node, graph, labels);

            for(int i=0;i<26;i++) {
                freq[i] += childFreq[i];
            }
        }
        ans[node] = freq[labels.charAt(node) - 'a'];

        return freq;
    }
}


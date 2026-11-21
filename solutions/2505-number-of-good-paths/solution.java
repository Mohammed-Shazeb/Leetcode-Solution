class Solution {
    int[] parent;
    int[] rank;

    public int find(int x) {
        if (x == parent[x]) {
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    public void union(int x, int y) {
        int xParent = find(x);
        int yParent = find(y);

        if (xParent == yParent) {
            return;
        }

        if (rank[xParent] > rank[yParent]) {
            parent[yParent] = xParent;
        } else if (rank[xParent] < rank[yParent]) {
            parent[xParent] = yParent;
        } else {
            parent[xParent] = yParent;
            rank[yParent]++;
        }
    }

    public int numberOfGoodPaths(int[] vals, int[][] edges) {
        int n = vals.length;

        parent = new int[n];
        rank = new int[n];
        Arrays.fill(rank, 1);

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        TreeMap<Integer, List<Integer>> valToNodes = new TreeMap<>();

        for (int i = 0; i < n; i++) {
            int value = vals[i];

            valToNodes.putIfAbsent(value, new ArrayList<>());
            valToNodes.get(value).add(i);
        }

        int result = n;

        boolean[] isActive = new boolean[n];

        for (Map.Entry<Integer, List<Integer>> entry : valToNodes.entrySet()) {
            List<Integer> nodes = entry.getValue();

            for (int u : nodes) {
                for (int v : adj.get(u)) {
                    if (isActive[v]) {
                        union(u, v);
                    }
                }
                isActive[u] = true;
            }
            List<Integer> tumhareParents = new ArrayList<>();
            
            for (int u : nodes) {
                tumhareParents.add(find(u));
            }

            Collections.sort(tumhareParents);
            int sz = tumhareParents.size();

            for (int j = 0; j < sz; j++) {
                long count = 0;
                int curParent = tumhareParents.get(j);

                while (j < sz && tumhareParents.get(j) == curParent) {
                    j++;
                    count++;
                }
                j--;
                result += (int) ((count * (count - 1)) / 2);
            }
        }
        return result;
    }
}


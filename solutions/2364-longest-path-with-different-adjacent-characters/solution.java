class Solution {
    private int res;

    public int dfs(ArrayList<Integer>[] graph, int curr, int parent, String s) {
        int longest = 0;
        int secondLongest = 0;

        for(int child:graph[curr]) {
            if(child==parent) continue;

            int childLongestLen = dfs(graph, child, curr, s);

            if(s.charAt(child) == s.charAt(curr)) continue;

            if(childLongestLen > longest) {
                secondLongest=longest;
                longest = childLongestLen;
            }
            else if(childLongestLen <= longest && childLongestLen >= secondLongest) {
                secondLongest=childLongestLen;
            }

        }
        int neecheHiMilgayaAnswer = longest + secondLongest + 1; // (1)
        int koiEkAcha = Math.max(longest, secondLongest) + 1; // (2)
        int onlyRootAcha = 1; // (3)

        res = Math.max(res, Math.max(neecheHiMilgayaAnswer, Math.max(koiEkAcha, onlyRootAcha)));
        
        // Most important part
        return Math.max(koiEkAcha, onlyRootAcha);
    }
    
    public int longestPath(int[] parent, String s) {
        int n = parent.length;
        res = Integer.MIN_VALUE;

        ArrayList<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();

        for (int i=1;i<parent.length;i++) {
            int u = i;
            int v = parent[i];

            graph[u].add(v);
            graph[v].add(u);
        }

        dfs(graph, 0, -1, s);
        return res;
    }
}

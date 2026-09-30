class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int n = seq.length();
        int res[] = new int[n];
        int d =0;

        for(int i=0;i<n;i++) {
            char curr = seq.charAt(i);
            if(curr=='(') {
                d++;
                if(d%2==0) {
                    res[i] = 0;
                } else {
                    res[i] =1;
                }
            } else {
                if(d%2==0) {
                    res[i] = 0;
                } else {
                    res[i] = 1;
                }
                d--;
            }
        }
        return res;
    }
}

class Solution {
    public int reverseDegree(String s) {
        int ans = 0;
        for(int i=0; i<s.length(); i++) {
            char curr = s.charAt(i);
            int idxRev = 26 - (curr - 'a');

            ans += ((i+1) * idxRev);
        }
        return ans;
    }
}

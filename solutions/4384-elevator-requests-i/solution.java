class Solution {
    public int elevatorRequests(int n, int[] requests) {
        // 2+1+3+1

        int ans = requests[0];

        for(int i=1;i<requests.length;i++) {
            ans += Math.abs(requests[i] - requests[i-1]);
        }
        return ans;
    }
}

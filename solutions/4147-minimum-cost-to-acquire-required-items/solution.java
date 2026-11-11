class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        long min = Math.min((long) costBoth, (long) cost1 + cost2);
        long need = (long) need1 - need2;

        long ans1 = Long.MAX_VALUE;
        long ans2 = Long.MAX_VALUE;
        long ans3 = Long.MAX_VALUE;
        long ans4 = Long.MAX_VALUE;

        if (costBoth <= (long) cost1+cost2) {
            ans1 = (long)costBoth * Math.max(need1, need2);

            if (need >= 0) {
                ans2 = (long)costBoth*need2 + (long)cost1 * (need1-need2);
            } else {
                ans3 = (long)costBoth * need1 + (long)cost2 * (need2-need1);
            }
        }
        ans4 = (long)cost1*need1 + (long)cost2*need2;

        return Math.min(Math.min(ans1, ans2), Math.min(ans3, ans4));
    }
}

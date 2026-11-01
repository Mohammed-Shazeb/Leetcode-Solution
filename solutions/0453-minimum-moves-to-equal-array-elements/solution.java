class Solution {
    public int minMoves(int[] nums) {
        int minFromTheArr = Integer.MAX_VALUE;

        for (int num : nums) {
            minFromTheArr = Math.min(minFromTheArr, num);
        }

        int moves = 0;

        for (int curr : nums) {
            moves += (curr - minFromTheArr);
        }

        return moves;
    }
}

class Solution {
    public int stoneGameVI(int[] aliceValues, int[] bobValues) {
        int n = aliceValues.length;

        Integer[] indices = new Integer[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, (a, b) ->
            (bobValues[b] + aliceValues[b]) -
            (bobValues[a] + aliceValues[a])
        );

        int aliceScore = 0;
        int bobScore = 0;

        for (int i = 0; i < n; i++) {
            int index = indices[i];

            if (i % 2 == 0) {
                aliceScore += aliceValues[index];
            } else {
                bobScore += bobValues[index];
            }
        }

        if (aliceScore > bobScore) {
            return 1;
        } else if (aliceScore < bobScore) {
            return -1;
        }

        return 0;
    }
}

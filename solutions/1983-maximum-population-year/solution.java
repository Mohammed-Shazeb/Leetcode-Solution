class Solution {
    public int maximumPopulation(int[][] logs) {
        int diff[] = new int[101];

        for (int[] log : logs) {
            int birth = log[0];
            int death = log[1];

            diff[birth - 1950] += 1;
            diff[death - 1950] -= 1;
        }

        int currentPopulation = 0;
        int max = 0;
        int maxIdx = 0;

        for (int i = 0; i < 100; i++) {
            currentPopulation += diff[i];

            if (currentPopulation > max) {
                max = currentPopulation;
                maxIdx = i;
            }
        }

        return maxIdx + 1950;
    }
}

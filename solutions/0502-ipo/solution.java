class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        int i = 0;

        int newProfits[][] = new int[n][3];

        for (int j = 0; j < n; j++) {
            newProfits[j][0] = profits[j];
            newProfits[j][1] = capital[j];
            newProfits[j][2] = j;
        }

        Arrays.sort(newProfits, (a, b) -> Integer.compare(a[1], b[1]));

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[0], a[0])
        );

        while (k > 0) {
            
            while (i < n && newProfits[i][1] <= w) {
                pq.add(newProfits[i]);
                i++;
            }

            if (pq.isEmpty()) {
                break;
            }

            int arr[] = pq.poll();
            int profit = arr[0];
            w += profit;
            k--;
        }
        return w;
    }
}

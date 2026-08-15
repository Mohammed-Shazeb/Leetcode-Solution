class Solution {
    public long minCost(int m, int n, int[][] penalty) {
        long[][][] dist = new long[m][n][2];

        for (long[][] row : dist)
            for (long[] col : row)
                Arrays.fill(col, Long.MAX_VALUE);

        // gives the state with the smallest cost
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[3]));

        // row, col, turn, cost 
        dist[0][0][1] = 1;
        pq.offer(new long[]{0, 0, 1, 1});

        int[][] dir = {{0,1}, {1,0}, {0,-1}, {-1,0}};

        while(!pq.isEmpty()) {
            long curr[] = pq.poll();

            int row = (int)curr[0];
            int col = (int)curr[1];
            int turn = (int)curr[2];
            long cost = curr[3];

            if(cost != dist[row][col][turn]) continue;
            
            if (row == m - 1 && col == n - 1)
                return cost;

            int nextTurn = 1-turn;

            for(int d[]:dir) {

                int newRow = row + d[0];
                int newCol = col + d[1];

                if (newRow < 0 || newRow >= m || newCol < 0 || newCol >= n)
                    continue;


                boolean allowed = turn == 1 
                ? ((d[0] == 0 && d[1] == 1) || (d[0]==1 && d[1]==0)) 
                : ((d[0] ==0 && d[1]==-1) || (d[0]==-1 && d[1]==0));

                long newCost = cost + (long)(newRow + 1) * (newCol + 1);

                if(!allowed) {
                    newCost += penalty[row][col];
                }

                if(newCost< dist[newRow][newCol][nextTurn]) {
                    dist[newRow][newCol][nextTurn] = newCost;
                    pq.add(new long[]{newRow, newCol, nextTurn, newCost});
                }
            }
            long newCost = cost + penalty[row][col];

            if (newCost < dist[row][col][nextTurn]) {
                dist[row][col][nextTurn] = newCost;
                pq.offer(new long[]{row, col, nextTurn, newCost});
            }
        }

      

        return -1;
    }
}

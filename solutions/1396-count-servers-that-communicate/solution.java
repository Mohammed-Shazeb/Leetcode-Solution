class Solution {
    public int countServers(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int res = 0;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {

                if (grid[i][j] == 0) continue;

                int temp = 0;

                for (int k = 0; k < col; k++) {
                    if (grid[i][k] == 1) temp++;
                }

                for (int k = 0; k < row; k++) {
                    if (grid[k][j] == 1) temp++;
                }

                if (temp > 2) res++;
            }
        }

        return res;
    }
}


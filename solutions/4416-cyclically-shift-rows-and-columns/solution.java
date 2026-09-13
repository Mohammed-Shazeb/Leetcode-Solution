class Solution {
    public void reverseRow(int[][] grid, int row, int start, int end) {
        while (start < end) {
            int temp = grid[row][start];

            grid[row][start] = grid[row][end];
            grid[row][end] = temp;

            start++;
            end--;
        }
    }

    public void reverseCol(int[][] grid, int col, int start, int end) {
        while (start < end) {
            int temp = grid[start][col];

            grid[start][col] = grid[end][col];
            grid[end][col] = temp;

            start++;
            end--;
        }
    }

    public void shiftRow(int[][] grid, int row, int k) {
        int n = grid[row].length;
        k = k % n;

        reverseRow(grid, row, 0, k - 1);
        reverseRow(grid, row, k, n - 1);
        reverseRow(grid, row, 0, n - 1);
    }

    public void shiftCol(int[][] grid, int col, int k) {
        int n = grid.length;
        k = k % n;

        reverseCol(grid, col, 0, k - 1);
        reverseCol(grid, col, k, n - 1);
        reverseCol(grid, col, 0, n - 1);
    }

    public int[][] cyclicShift(int n, int[][] grid, int[] rowShift, int[] colShift) {
        for (int i = 0; i < rowShift.length; i++) {
            shiftRow(grid, i, rowShift[i]);
        }
        for (int i = 0; i < colShift.length; i++) {
            shiftCol(grid, i, colShift[i]);
        }
        return grid;
    }
}

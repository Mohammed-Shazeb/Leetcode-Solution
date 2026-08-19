class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Set<String> reserved = new HashSet<>();
        Set<Integer> reservedRows = new HashSet<>();

        for (int[] seat : reservedSeats) {
            reserved.add(seat[0] + "," + seat[1]);
            reservedRows.add(seat[0]);
        }

        int count = 0;

        for (int row : reservedRows) {
            boolean group1 = !reserved.contains(row + ",2") &&
                             !reserved.contains(row + ",3") &&
                             !reserved.contains(row + ",4") &&
                             !reserved.contains(row + ",5");

            boolean group2 = !reserved.contains(row + ",4") &&
                             !reserved.contains(row + ",5") &&
                             !reserved.contains(row + ",6") &&
                             !reserved.contains(row + ",7");

            boolean group3 = !reserved.contains(row + ",6") &&
                             !reserved.contains(row + ",7") &&
                             !reserved.contains(row + ",8") &&
                             !reserved.contains(row + ",9");

            if (group1 && group3) {
                count += 2;
            } else if (group1) {
                count++;
            } else if (group3) {
                count++;
            } else if (group2) {
                count++;
            }
        }
        int remainingRows = n - reservedRows.size();
        count += remainingRows * 2;

        return count;
    }
}

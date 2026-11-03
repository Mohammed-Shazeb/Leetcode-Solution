class Solution {
    public long minimumMaxValue(int n, int index, int value) {
        if (n == 1) return value;
        if (value < 2) return -1;

        long spf = value;

        if (value % 2 != 0) {
            for (long i = 3; i * i <= value; i += 2) {
                if (value % i == 0) {
                    spf = i;
                    break;
                }
            }
        } else {
            spf = 2;
        }

        long first = value;

        if (index > 0) {
            if (value % 2 == 0) first = value - 2L * index;
            else first = value - spf - 2L * (index - 1);
        }

        if (first < 1) return -1;
        if (index == n - 1) return value;
        if (value % 2 == 0) return value + 2L * (n - index - 1);

        return value + spf + 2L * (n - index - 2);
    }
}

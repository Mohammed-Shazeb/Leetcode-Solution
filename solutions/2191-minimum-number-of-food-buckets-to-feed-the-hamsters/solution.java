class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int[] arr = new int[n];
        int h = 0, res = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                h++;

                boolean left = (i > 0 && hamsters.charAt(i - 1) == '.');
                boolean right = (i + 1 < n && hamsters.charAt(i + 1) == '.');

                if (!left && !right)
                    return -1;

                if (left)
                    arr[i - 1]++;

                if (right)
                    arr[i + 1]++;
            }
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] == 2) {
                res++;

                arr[i - 1] = -1;
                arr[i + 1] = -1;

                if (i - 2 >= 0 && arr[i - 2] > 0)
                    arr[i - 2]--;

                if (i + 2 < n && arr[i + 2] > 0)
                    arr[i + 2]--;

                arr[i] = 0;
            }
        }

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H' && arr[i] != -1) {
                res++;
            }
        }

        return res;
    }
}

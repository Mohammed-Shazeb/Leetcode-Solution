class Solution {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        sortByDigitSum(sorted);

        int swaps = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] == sorted[i]) {
                continue;
            }

            int idx = map.get(sorted[i]);

            swap(nums, i, idx);

            // Update the current indices after swapping
            map.put(nums[i], i);
            map.put(nums[idx], idx);

            swaps++;
        }

        return swaps;
    }

    private void sortByDigitSum(int[] arr) {
        Integer[] temp = Arrays.stream(arr).boxed().toArray(Integer[]::new);

        Arrays.sort(temp, (a, b) -> {
            int diff = digitSum(a) - digitSum(b);
            return diff != 0 ? diff : a - b;
        });

        for (int i = 0; i < arr.length; i++) {
            arr[i] = temp[i];
        }
    }

    private int digitSum(int n) {
        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }

        return sum;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}

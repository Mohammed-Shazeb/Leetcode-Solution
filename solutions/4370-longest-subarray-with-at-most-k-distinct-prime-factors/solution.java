class Solution {
    public int longestSubarray(int[] nums, int k) {
        
        
        List<List<Integer>> factors = new ArrayList<>();

        for (int num : nums) {

            List<Integer> primeFactors = new ArrayList<>();
            int temp = num;

            for (int i = 2; i * i <= temp; i++) {

                if (temp % i == 0) {
                    primeFactors.add(i);

                    while (temp % i == 0) {
                        temp /= i;
                    }
                }
            }

            // If remaining number is prime
            if (temp > 1) {
                primeFactors.add(temp);
            }

            factors.add(primeFactors);
        }


        Map<Integer, Integer> map = new HashMap<>();
        int left = 0;
        int maxLen = 0;
        
        for(int right=0;right<nums.length;right++) {

            for (int prime : factors.get(right)) {
                map.put(prime, map.getOrDefault(prime, 0) + 1);
            }


            while (map.size() > k) {
                // Remove factors of nums[left]
                for (int prime : factors.get(left)) {
                    map.put(prime, map.get(prime) - 1);

                    if (map.get(prime) == 0) {
                        map.remove(prime);
                    }
                }

                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}

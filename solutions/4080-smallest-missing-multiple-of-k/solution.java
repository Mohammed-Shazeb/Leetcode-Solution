class Solution {
    public int missingMultiple(int[] nums, int k) {
        // 8,2,3,4,6 => 2,2,4,6,8    k=2     
        // make a set of int 
        // sort the arr nums and add the sorted arr into the nums
        // loop from i = 1 to 100
        // if k*i doesnt exist in the set ans = k*1 break
        // return ans

        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int ans = 0;

        for (int i = 1; i <= 101; i++) {
            if (!set.contains(k * i)) {
                ans = k * i;
                break;
            }
        }

        return ans; 
    }
}

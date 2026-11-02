class Solution {
    public int minMoves2(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        int medium = nums[n / 2];

        int res = 0;

        for (int i = 0; i < n; i++) {
            res += Math.abs(nums[i] - medium);
        }

        return res;
    }
}


/*
 
1, 2, 3

   1, 2, 3
      
      1 -> 0
      |    |
      


      1 -> 2 


       [1,10,2,9]
       4+5+3+4

*/

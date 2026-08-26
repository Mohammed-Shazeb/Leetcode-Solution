class Solution {
    public List<List<Integer>> findDisappearedNumbers(int[] nums, int lower, int upper) {
        // [3,9,7], lower = 1, upper = 12
        // missing no -> 1,2,4,5,6,8,10,11,12
        // make an bool arr -> 1,2,3,4,5,6,7,8,9,10,11,12
        //                     t,t,f,t,t,t,f,t,f,t, t, t
        // iterate thorugh this bool arr add those el in the list whose value is t and add that list in main res list in the 2d list
        // lower <= smallest , upper >= largest
        // if lower > smallest return the range of l,u
        // upper < highest return empty

        int n = nums.length;

        List<List<Integer>> res = new ArrayList<>();

        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        boolean bool[] = new boolean[upper+1];
        for(int i=lower;i<=upper;i++) {
            if(!set.contains(i))
                bool[i] = true;
        }
        
        
        List<Integer> temp = new ArrayList<>();

        for (int i = lower; i <= upper; i++) {

            if (bool[i]) {

                if (temp.isEmpty()) {
                    temp.add(i);       // start of range
                }

            } else {

                if (!temp.isEmpty()) {
                    temp.add(i - 1);   // end of range
                    res.add(temp);
                    temp = new ArrayList<>();
                }
            }
        }

        // If range continues until upper
        if (!temp.isEmpty()) {
            temp.add(upper);
            res.add(temp);
        }

        return res;
    }
}

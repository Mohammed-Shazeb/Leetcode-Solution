class Solution {
    public int palindromeCost(String s) {
        int left = 0;
        int right = s.length()-1;
        int cost=0;

        while(left<right) {
            int a = s.charAt(left);
            int b = s.charAt(right);
            int pairCost= Math.min(Math.abs(a-b), 26-Math.abs(a-b));
            cost += pairCost;
            left++;
            right--;
        }
        return cost;
    }
        
    public int minOperations(String s) {
        int minCost = Integer.MAX_VALUE;
        int cost = 0;

        for(int i=0;i<s.length();i++) {

            String leftRotate = s.substring(i) + s.substring(0,i);
            cost = (i+palindromeCost(leftRotate));
            minCost = Math.min(minCost, cost); 
        }
        return minCost;
    }
}
// loop through i=0 -> n-1
// sub(i+1) + sub(0,i+1)
// call the function which calculates the cost and this will reutrn the cost for that string
// cost += (i + fn cost)
// get the min cost 
// return the min cost

class Solution {
    public int maxDepth(String s) {
        // (1+(2*3)+((8)/4))+1
        // ( (  c= 2 max count = 2 then  ) c = 1 ( 
            
        int count = 0;
        int maxCount = 0;

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);

            if (curr == '(') {
                count++;
                maxCount = Math.max(maxCount, count);
            }

            if (curr == ')') {
                count--;
            }
        }

        return maxCount;
    }
}

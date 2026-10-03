class Solution {
    public int longestValidParentheses(String s) {

        int openCount = 0;
        int closeCount = 0;
        int maxCount = 0;

        // Forward
        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                openCount++;
            } else {
                closeCount++;
            }

            if (openCount == closeCount) {
                maxCount = Math.max(maxCount, openCount + closeCount);
            }

            if (closeCount > openCount) {
                openCount = 0;
                closeCount = 0;
            }
        }

        openCount = 0;
        closeCount = 0;

        for (int i = s.length() - 1; i >= 0; i--) {

            if (s.charAt(i) == '(') {
                openCount++;
            } else {
                closeCount++;
            }

            if (openCount == closeCount) {
                maxCount = Math.max(maxCount, openCount + closeCount);
            }

            if (openCount > closeCount) {
                openCount = 0;
                closeCount = 0;
            }
        }

        return maxCount;
    }
}

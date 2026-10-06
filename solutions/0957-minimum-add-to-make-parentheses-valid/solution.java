class Solution {
    public int minAddToMakeValid(String s) {
        int openCount = 0;
        int closeCount = 0;
        int extra = 0;

        // Forward  → detects extra ')'
        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                openCount++;
            } else {
                closeCount++;
            }

            if (closeCount > openCount) {
                extra += closeCount - openCount;
                openCount = 0;
                closeCount = 0;
            }
        }

        // Backward → detects extra '('

        openCount = 0;
        closeCount = 0;

        for (int i = s.length() - 1; i >= 0; i--) {

            if (s.charAt(i) == '(') {
                openCount++;
            } else {
                closeCount++;
            }

        
            if (openCount > closeCount) {
                extra += openCount - closeCount;
                openCount = 0;
                closeCount = 0;
            }
        }

        return extra;
    }
}

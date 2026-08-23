class Solution {
    public boolean sumGame(String num) {

        int n = num.length();
        int countQues = 0;

        int countLeft = 0;
        int countRight = 0;

        int sumLeft = 0;
        int sumRight = 0;

        for (int i = 0; i < n; i++) {

            char c = num.charAt(i);

            if (c == '?') {
                countQues++;
            } else {
                if (i < n / 2) {
                    sumLeft += c - '0';
                } else {
                    sumRight += c - '0';
                }
            }
            if (c == '?') {
                if (i < n / 2) {
                    countLeft++;
                } else {
                    countRight++;
                }
            }
        }

        if (countQues % 2 == 1) return true;

         

        int LEFT = 2*sumLeft + 9 * countLeft;
        int RIGHT = 2*sumRight + 9 * countRight;

        if (LEFT == RIGHT) { // Bob wins
            return false;
        }

        return true;
    }
}

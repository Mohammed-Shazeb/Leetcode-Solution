class Solution {
    public boolean[] transformStr(String s, String[] strs) {
        boolean ans[] = new boolean[strs.length];

        // count 1 in s 
        int onesInS = 0;
        for (char c : s.toCharArray()) {
            if (c == '1')
                onesInS++;
        }

        for (int k = 0; k < strs.length; k++) {

            String curr = strs[k];

            int onesInOneCurr = 0;

            for (char ch : curr.toCharArray()) {
                if (ch == '1') {
                    onesInOneCurr++;
                }
            }

            if (onesInOneCurr > onesInS) {
                ans[k] = false;
                continue;
            }

            int need = onesInS - onesInOneCurr;

            // Put those required 1s as far right as possible.
            char[] target = curr.toCharArray();

            for (int i = target.length - 1; i >= 0 && need > 0; i--) {
                if (target[i] == '?') {
                    target[i] = '1';
                    need--;
                }
            }

            // Remaining ? become 0
            for (int i = 0; i < target.length; i++) {
                if (target[i] == '?') {
                    target[i] = '0';
                }
            }

            boolean possible = true;
            int j = 0; 
            for (int i = 0; i < s.length(); i++) {

                if (s.charAt(i) == '1') {
                    while (j < target.length && target[j] != '1') {
                        j++;
                    }

                    if (j == target.length) {
                        possible = false;
                        break;
                    }

                    if (j < i) {
                        possible = false;
                        break;
                    }
                    j++;
                }
            }
            ans[k] = possible;
        }
        return ans;
    }
}

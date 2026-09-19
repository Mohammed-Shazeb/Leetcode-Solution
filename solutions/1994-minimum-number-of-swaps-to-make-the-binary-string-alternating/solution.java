class Solution {
    public String alternate(String s, char ch) {
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            str.append(ch);

            if (ch == '0')
                ch = '1';
            else
                ch = '0';
        }

        return str.toString();
    }

    public int minSwaps(String s) {
        int zero = 0;
        int one = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0')
                zero++;
            else
                one++;
        }

        int ans = Integer.MAX_VALUE;

        // Pattern starting with 0
        String str = alternate(s, '0');

        int count = 0;
        int strZero = 0;
        int strOne = 0;

        for (int i = 0; i < s.length(); i++) {
            if (str.charAt(i) == '0')
                strZero++;
            else
                strOne++;

            if (s.charAt(i) != str.charAt(i))
                count++;
        }

        if (zero == strZero && one == strOne && count % 2 == 0)
            ans = Math.min(ans, count / 2);

        // Pattern starting with 1
        str = alternate(s, '1');

        count = 0;
        strZero = 0;
        strOne = 0;

        for (int i = 0; i < s.length(); i++) {
            if (str.charAt(i) == '0')
                strZero++;
            else
                strOne++;

            if (s.charAt(i) != str.charAt(i))
                count++;
        }

        if (zero == strZero && one == strOne && count % 2 == 0)
            ans = Math.min(ans, count / 2);

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}

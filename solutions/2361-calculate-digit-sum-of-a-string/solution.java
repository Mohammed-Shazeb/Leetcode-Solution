class Solution {
    public String digitSum(String s, int k) {
        /*
        while len <= k
            take the first k digit then add it 
            if len of the curr sum window is <k then just add the remaining
            new stringbuilder
            repeat this till the sb size is <=k
        */

        while (s.length() > k) {
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < s.length(); i += k) {
                int sum = 0;

                for (int j = i; j < Math.min(i + k, s.length()); j++) {
                    sum += s.charAt(j) - '0';
                }

                sb.append(sum);
            }

            s = sb.toString();
        }

        return s;

    }
}

class Solution {
    public int countRotations(String s, int k) {
        String res = s + s;
        int n = s.length();
        int count=0;

        for (int i = 0; i < n; i++) {
            int score = 0;

            for (int j = i; j < i + n - 1; j++) {
                if (res.charAt(j) == res.charAt(j + 1)) {
                    score++;
                }
            }

            if(score==k) {
                count++;
            }
        }
        return count;
    }
}

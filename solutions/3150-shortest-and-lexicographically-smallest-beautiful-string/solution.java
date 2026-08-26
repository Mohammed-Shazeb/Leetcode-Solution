class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        int n = s.length();

        int left = 0;
        int countOnes = 0;
        String result = "";

        for (int right = 0; right < n; right++) {

            if (s.charAt(right) == '1') {
                countOnes++;
            }

            while (countOnes > k) {
                if (s.charAt(left) == '1') {
                    countOnes--;
                }
                left++;
            }

            while (countOnes == k && s.charAt(left) == '0') {
                left++;
            }

            if (countOnes == k) {
                String temp = s.substring(left, right + 1);

                if (result.isEmpty()  // result is empty
                        || temp.length() < result.length()  // temp is smaller
                        || (temp.length() == result.length() && temp.compareTo(result) < 0)) {   // temp == res and temp is lexi smaller than res 
                    result = temp;
                }
            }
        }

        return result;
    }
}

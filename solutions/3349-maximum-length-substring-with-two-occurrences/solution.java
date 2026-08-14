class Solution {
    public int maximumLengthSubstring(String s) {
        int freq[] = new int[26];

        int n = s.length();
        

        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < n; right++) {
            freq[s.charAt(right) - 'a']++;

            while (freq[s.charAt(right) - 'a'] > 2) {
                freq[s.charAt(left) - 'a']--;
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}

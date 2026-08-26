class Solution {
    public boolean isPalindromic(String s) {
        StringBuilder binary = new StringBuilder();

        for (char c : s.toCharArray()) {
            binary.append(String.format("%8s", Integer.toBinaryString(c)).replace(' ', '0'));
        }

        int left = 0;
        int right = binary.length() - 1;

        boolean isPalindrome = true;

        while (left < right) {
            if (binary.charAt(left) != binary.charAt(right)) {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }
        return isPalindrome;
    }
}

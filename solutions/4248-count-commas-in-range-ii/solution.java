class Solution {
    public long countCommas(long n) {
        if(999<n && n<=999999L) return n-999L;
        if(999999L<n && n<=999999999L) return 999000L + 2*(n-999999L);
        if(999999999L<n && n<=999999999999L) return 999000L + 2*999000000L + 3*(n-999999999L);
        if(999999999999L<n && n<1000000000000000L) return 999000L + 2*999000000L + 3*999000000000L + 4*(n-999999999999L);
        if (n == 1000000000000000L) return 3998998998999005L;

        return 0;
    }
}

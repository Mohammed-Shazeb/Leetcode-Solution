class Solution {
    public int mySqrt(int x) {
        if (x == 0) return 0;
        if(x == 1) return 1;

        long guess = x;

        while(guess * guess > x) {
            guess = (guess + x / guess) / 2;
        }
        return (int) guess;
    }
}


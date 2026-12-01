class Solution {
    public double myPow(double x, int n) {
        if (n == 0) {
            return 1.0;
        }
        if (x == 1 || x == 0) {
            return x;
        }

        long p = n > 0 ? n : (long) n * -1;
        double ans = 1.0;

        while (p > 0) {
            if (p % 2 == 0) {
                x = x * x;
                p = p / 2;
            } else {
                ans = ans * x;
                p = p - 1;
            }
        }

        return n > 0 ? ans : (double) 1 / (double) ans;
    }
}
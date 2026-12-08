class Solution {
    public double myPow(double x, int n) {
        if (x == 1 || n == 1) {
            return x;
        }

        if (n == 0) {
            return 1;
        }

        long temp = n > 0 ? (long) n : (long) n * -1;

        double ans = 1.0;

        while (temp > 0) {
            if (temp % 2 == 1) {
                ans *= x;
                temp = temp - 1;
            }

            x = x * x;
            temp = temp / 2;
        }

        return n > 0 ? ans : 1 / ans;
    }
}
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
        ans = solve(ans, x, p);

        return n > 0 ? ans : (double) 1 / (double) ans;
    }

    private double solve(double ans, double x, long p) {
        if (p <= 0) {
            return ans;
        }

        if (p % 2 == 0) {
            return solve(ans, x * x, (long) p / 2);
        } else {
            ans = ans * x;
            return solve(ans, x, p - 1);
        }
    }
}
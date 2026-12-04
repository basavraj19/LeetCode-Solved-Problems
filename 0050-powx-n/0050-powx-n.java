class Solution {
    public double myPow(double x, int n) {
        if (x == 1 || x == 0) {
            return x;
        }

        long temp = n > 0 ? n : (long) n * -1;
        double ans = 1.0;

        ans = solve(ans, x, temp);

        return n > 0 ? ans : 1 / ans;
    }

    private double solve(double ans, double x, long n) {

        if (n == 0) {
            return ans;
        }

        if (n % 2 == 0) {
            ans = solve(ans, x * x, n / 2);
        } else {
            ans = solve(ans * x, x, n - 1);
        }

        return ans;
    }
}
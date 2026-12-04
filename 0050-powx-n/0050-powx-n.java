class Solution {
    public double myPow(double x, int n) {
        if (x == 1 || x == 0) {
            return x;
        }

        long temp = n > 0 ? n : (long) n * -1;
        double ans = 1.0;

        while (temp > 0) {
            if (temp % 2 == 0) {
                x *= x;
                temp /= 2;
            } else {
                ans *= x;
                temp -= 1;
            }
        }
        
        return n > 0 ? ans : 1 / ans;
    }
}
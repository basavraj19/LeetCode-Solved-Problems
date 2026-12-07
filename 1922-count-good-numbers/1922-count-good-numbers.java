class Solution {
    public int countGoodNumbers(long n) {
        if (n == 1) {
            return 5;
        }

        long mod = 1000000007;

        long oddIndCount = n / 2;
        long evenIndCount = n - oddIndCount;

        long evenWays = power(5, evenIndCount);
        long oddWays = power(4, oddIndCount);

        int result = (int) ((evenWays * oddWays) % mod);

        return result;
    }

    private long power(long x, long n) {
        if (x == 1) {
            return x;
        }

        if (n == 0) {
            return 1;
        }
        long ans = 1;
        long mod = 1000000007;

        x = x % mod;

        while (n > 0) {
            if (n % 2 == 0) {
                x = (x * x) % mod;
                n = n / 2;
            } else {
                ans = (ans * x) % mod;
                n = n - 1;
            }
        }

        return ans;
    }
}
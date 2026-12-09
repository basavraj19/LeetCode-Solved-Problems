class Solution {
    public int countGoodNumbers(long n) {
        long oddIndCount = (long) n / 2;
        long evenIndCount = n - oddIndCount;

        long evenWays = power(5, evenIndCount);
        long oddWays = power(4, oddIndCount);
        int mod = 1000000007;

        return (int) ((evenWays * oddWays) % mod);
    }

    private long power(long x, long n) {
        long ans = 1;
        int mod = 1000000007;
        ans = ans % mod;
        while (n > 0) {
            if (n % 2 == 1) {
                ans = (ans * x) % mod;
                n = n - 1;
            }

            x = (x * x) % mod;
            n /= 2;
        }

        return ans % mod;
    }
}
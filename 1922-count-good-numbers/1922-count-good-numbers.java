class Solution {
    public int countGoodNumbers(long n) {
        long oddIndCount = (long) n / 2;
        long evenIndCount = n - oddIndCount;

        int mod = 1000000007;
        long ans = 1 % mod;
        long evenWays = power(5, evenIndCount, ans);
        long oddWays = power(4, oddIndCount, ans);

        return (int) ((evenWays * oddWays) % mod);
    }

    private long power(long x, long n, long ans) {
        if (n == 0) {
            return ans;
        }
        int mod = 1000000007;
        if (n % 2 == 1) {
            ans = (ans * x) % mod;
            n--;
        }

        x = (x * x) % mod;
        n = n / 2;

        return power(x, n, ans);
    }
}
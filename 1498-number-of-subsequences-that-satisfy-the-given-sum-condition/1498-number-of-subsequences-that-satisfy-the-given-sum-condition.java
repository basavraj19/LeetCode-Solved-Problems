class Solution {
    public int numSubseq(int[] nums, int target) {
        Arrays.sort(nums);
        int ans = 0, mod = 1000000007;
        int power[] = new int[nums.length];
        power[0] = 1;

        for (int i = 1; i < nums.length; i++) {
            power[i] = (power[i - 1] * 2) % mod;
        }

        int low = 0, high = nums.length - 1;

        while (low <= high) {
            if (nums[low] + nums[high] <= target) {
                ans = (ans + power[high - low]) % mod;
                low++;
            } else {
                high--;
            }
        }

        return ans;
    }
}
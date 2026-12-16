
import java.util.Arrays;

class Solution {
    public int numSubseq(int[] nums, int target) {
        Arrays.sort(nums);

        int MOD = 1_000_000_007;
        int n = nums.length;

        int[] power = new int[n];
        power[0] = 1;

        for (int i = 1; i < n; i++) {
            power[i] = (int) ((2L * power[i - 1]) % MOD);
        }

        int low = 0;
        int high = n - 1;
        int ans = 0;

        while (low <= high) {

            if (nums[low] + nums[high] <= target) {

                ans = (ans + power[high - low]) % MOD;
                low++;

            } else {
                high--;
            }
        }

        return ans;
    }
}

class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        return solve(nums, 0, ans);
    }

    private List<List<Integer>> solve(int nums[], int ind, List<List<Integer>> ans) {
        if (ind >= nums.length) {
            ans.add(Arrays.stream(nums)
                    .boxed()
                    .collect(Collectors.toList()));
            return ans;
        }

        for (int i = ind; i < nums.length; i++) {
            int t = nums[i];
            nums[i] = nums[ind];
            nums[ind] = t;

            solve(nums, ind + 1, ans);

            t = nums[i];
            nums[i] = nums[ind];
            nums[ind] = t;
        }

        return ans;
    }
}
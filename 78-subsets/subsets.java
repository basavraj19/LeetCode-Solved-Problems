class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        return solve(nums, 0, new ArrayList<>(), ans);
    }

    private List<List<Integer>> solve(int nums[], int ind, List<Integer> arr, List<List<Integer>> ans) {
        if (ind >= nums.length) {
            ans.add(new ArrayList<>(arr));
            return ans;
        }

        arr.add(nums[ind++]);
        solve(nums, ind, arr, ans);
        arr.remove(arr.size() - 1);
        solve(nums, ind, arr, ans);
        return ans;
    }
}
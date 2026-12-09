class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums, 0, new ArrayList<>(), ans);

        return ans;
    }

    private void solve(int nums[], int ind, List<Integer> arr, List<List<Integer>> ans) {

        ans.add(new ArrayList<>(arr));

        for (int i = ind; i < nums.length; i++) {
            arr.add(nums[i]);
            solve(nums, i + 1, arr, ans);
            arr.remove(arr.size() - 1);
        }
    }
}
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        return getSubsets(nums, 0, new ArrayList<>(), ans);
    }

    private List<List<Integer>> getSubsets(int nums[], int ind, List<Integer> arr,
            List<List<Integer>> ans) {
        if (ind >= nums.length) {
            ans.add(new ArrayList<>(arr));
            return ans;
        }

        arr.add(nums[ind]);
        ans = getSubsets(nums, ind + 1, arr, ans);

        arr.remove(arr.size() - 1);
        ans = getSubsets(nums, ind + 1, arr, ans);

        return ans;
    }
}
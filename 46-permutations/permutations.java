class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int a[] = new int[nums.length];
        return solve(nums, a, new ArrayList<>(), ans);
    }

    private List<List<Integer>> solve(int nums[], int []a, List<Integer> arr, List<List<Integer>> ans) {
        if (arr.size() >= nums.length) {
            ans.add(new ArrayList<>(arr));
            return ans;
        }

        for(int i=0;i<nums.length;i++){
            if(a[i]!=1){
                arr.add(nums[i]);
                a[i] = 1;
                solve(nums, a, arr, ans);
                arr.remove(arr.size()-1);
                a[i] = 0;
            }
        }

        return ans;
    }
}
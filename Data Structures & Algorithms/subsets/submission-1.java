class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        backtrack(0, nums, new ArrayList<>());
        return result;
    }

    public void backtrack(int i, int[] nums, List<Integer> path) {
        result.add(new ArrayList<>(path));

        for(int idx = i; idx < nums.length; idx++) {
            path.add(nums[idx]);
            backtrack(idx + 1, nums, path);
            path.remove(path.size() - 1);
        }

    }
}

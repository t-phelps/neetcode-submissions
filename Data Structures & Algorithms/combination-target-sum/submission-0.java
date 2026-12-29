class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        backtrack(nums, 0, target, 0, new ArrayList<>());
        return result;
    }

    private void backtrack(int[] nums, int start, int target, int runningSum, List<Integer> path) {
        if(target == runningSum) {
            result.add(new ArrayList<>(path));
            return;
        }

        if(target < runningSum) {
            return;
        }

        for(int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            backtrack(nums, i, target, runningSum + nums[i], path);
            path.remove(path.size() - 1);
        }
    }
}

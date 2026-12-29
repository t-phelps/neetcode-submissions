class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        backtrack(nums, new ArrayList<>(), new HashSet<>());
        return result;
    }

    public void backtrack(int[] nums, List<Integer> path, Set<Integer> seen) {
        if(seen.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }

        for(int i = 0; i < nums.length; i++) {
            if(seen.contains(nums[i])) continue;

            path.add(nums[i]);
            seen.add(nums[i]);
            backtrack(nums, path, seen);
            path.remove(path.size() - 1);
            seen.remove(nums[i]);
        }
    }
}

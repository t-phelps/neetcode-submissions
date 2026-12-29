class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>(); 
        for(int i = 0; i < nums.length; i++){
          freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }

        ArrayList<ArrayList<Integer>> buckets = new ArrayList<>();
        for(int i = 0; i < nums.length + 1; i++) {
          buckets.add(new ArrayList<>());
        }

        for(Map.Entry<Integer, Integer> entry : freq.entrySet()) {
          int count = entry.getValue();
          int num = entry.getKey();
          buckets.get(count).add(num);
        }

        int[] result = new int[k];
        int idx = 0;
        for(int bucket = buckets.size() - 1; bucket > 0; bucket--) {
          for(int num: buckets.get(bucket)) {
            result[idx++] = num;

            if(idx == k) return result;
          }
        }
        return result;
    }
}
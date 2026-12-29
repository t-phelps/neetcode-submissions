class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>(); 
        for(int i = 0; i < nums.length; i++){
          freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> freq.get(b) - freq.get(a));
        for(Map.Entry<Integer, Integer> entry : freq.entrySet()){ // this can just be key set
          maxHeap.add(entry.getKey());
        }

        int[] result = new int[k];
        for(int i = 0; i < k; i++){
          result[i] = maxHeap.poll();
        }
        return result;
    }
}

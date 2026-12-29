class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<Integer, Integer>();
        for(int i = 0; i < nums.length; i++){
          freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 1) + 1);
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> Integer.compare(freqMap.get(b), freqMap.get(a)));
        for(Map.Entry<Integer, Integer> entry: freqMap.entrySet()) {
          maxHeap.add(entry.getKey());
        }

        int[] result = new int[k];
        for(int i = 0; i < k; i++) {
          result[i] = maxHeap.poll();
        }
        return result;
   }
}

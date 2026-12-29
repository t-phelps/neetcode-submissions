class Solution {
    /**
     * @param {number[]} nums
     * @param {number} k
     * @return {number[]}
     */
    topKFrequent(nums: number[], k: number): number[] {
        if(nums.length === 0) return [];

        const freqMap = new Map<number, number>();
        nums.forEach(num => freqMap.set(num, (freqMap.get(num) ?? 0) + 1));

        const buckets = Array.from(
            {length: nums.length + 1},
            () => []
        );

        for(const [key, value] of freqMap.entries()) {
            buckets[value].push(key);
        }

        const result: number[] = [];
        for(let i = nums.length; i > 0; i--) {
            const bucket = buckets[i];
            for(const num of bucket) {
                result.push(num);

                if(result.length === k){
                    return result;
                }
            }
        }
        return result;
    }
}

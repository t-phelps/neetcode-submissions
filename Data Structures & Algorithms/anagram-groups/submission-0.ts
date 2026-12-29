class Solution {
    /**
     * @param {string[]} strs
     * @return {string[][]}
     */
    groupAnagrams(strs: string[]): string[][] {
        
        const grouped = new Map<string, string[]>();
        for(const str of strs) {
            const sorted = str.split("").sort().join("");
            const arr = grouped.get(sorted) ?? [];
            arr.push(str);
            grouped.set(sorted, arr);
        }
        console.log(grouped);
        const result: string[][] = [];
        for(const [_, value] of grouped.entries()) {
            result.push(value);
        }
        return result;
    }
}

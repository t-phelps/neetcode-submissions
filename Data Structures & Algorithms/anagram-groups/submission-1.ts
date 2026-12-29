class Solution {
    /**
     * @param {string[]} strs
     * @return {string[][]}
     */
    groupAnagrams(strs: string[]): string[][] {
        
        const grouped = new Map<string, string[]>;
        for(const str of strs) {
            const sorted = str.split("").sort((a, b) => a.localeCompare(b)).join("");
            const seen = grouped.get(sorted) ?? [];
            seen.push(str);
            grouped.set(sorted, seen);
        }
        const result: string[][] = [];
        for(const [key, value] of grouped.entries()) {
            result.push(value);
        }
        return result;
    }
}

class Solution {
    /**
     * @param {string} s
     * @param {string} t
     * @return {boolean}
     */
    isAnagram(s: string, t: string): boolean {
        if(s.length !== t.length) return false;
        const frequency: number[] = new Array<number>(26).fill(0);

        const baseCode = 'a'.charCodeAt(0);

        for(let i = 0; i < s.length; i++) {
            frequency[s.charCodeAt(i) - baseCode]++;
            frequency[t.charCodeAt(i) - baseCode]--;
        }

        return frequency.every(c => c === 0);
    }
}

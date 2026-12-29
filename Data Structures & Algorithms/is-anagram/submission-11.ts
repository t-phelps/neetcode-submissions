class Solution {
    /**
     * @param {string} s
     * @param {string} t
     * @return {boolean}
     */
    isAnagram(s: string, t: string): boolean {
        if(s.length !== t.length) return false;

        const frequency = new Array<number>(26).fill(0);
        const aCode = 'a'.charCodeAt(0);
        for(let i = 0; i < s.length; i++) {
            frequency[s.charCodeAt(i) - aCode]++;
            frequency[t.charCodeAt(i) - aCode]--;
        }

        return frequency.every(num => num === 0);
    }
}

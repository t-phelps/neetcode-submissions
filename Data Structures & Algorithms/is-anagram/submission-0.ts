class Solution {
    /**
     * @param {string} s
     * @param {string} t
     * @return {boolean}
     */
    isAnagram(s: string, t: string): boolean {
        if(s.length !== t.length) return false;
        const frequency: number[] = new Array<number>(26).fill(0);

        const aCharCode = 'a'.charCodeAt(0);
        for(let i = 0; i < s.length; i++) {
            frequency[s.charCodeAt(i) - aCharCode]++;
        }

        for(let i = 0; i < t.length; i++) {
            frequency[t.charCodeAt(i) - aCharCode]--;
        }

        console.log(frequency.toString());

        for(let i = 0; i < 26; i++) {
            if(frequency[i] !== 0) return false;
        }

        return true;
    }
}

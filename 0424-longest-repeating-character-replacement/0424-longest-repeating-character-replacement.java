class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character,Integer> frqmap = new HashMap<>();
        int maxfrq = 0, rgt = 0, lft = 0, rslt = 0;
        for(rgt = 0; rgt < s.length(); rgt++){
            char chq = s.charAt(rgt);
            frqmap.put(chq, 1 + frqmap.getOrDefault(chq, 0));

            maxfrq = Math.max(maxfrq, frqmap.get(chq));
            int len = rgt - lft + 1;
            while (len - maxfrq > k){
                char rolloff = s.charAt(lft);
                frqmap.put(rolloff, frqmap.get(rolloff) - 1);
                maxfrq = Math.max(maxfrq, frqmap.get(rolloff));
                lft += 1;
                len = rgt - lft + 1;
            }
            len = rgt - lft + 1;
            rslt = Math.max(rslt, len);
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
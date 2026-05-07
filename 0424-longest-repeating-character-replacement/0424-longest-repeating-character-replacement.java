class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character,Integer> frqmap = new HashMap<>();
        int maxfrq = 0, n = s.length();
        int lft = 0, rgt = 0, maxlen = 0;
        for(rgt = 0; rgt < n; rgt++){
            char chq = s.charAt(rgt);
            frqmap.put(chq, 1 + frqmap.getOrDefault(chq, 0));
            maxfrq = Math.max(maxfrq, frqmap.get(chq));
            int curlen = rgt - lft + 1;
            // reached the limit on how many chars we can replace
            while (curlen - maxfrq > k){
                char rolloff = s.charAt(lft);
                frqmap.put(rolloff, frqmap.get(rolloff) - 1);
                maxfrq = Math.max(maxfrq, frqmap.get(rolloff));
                lft += 1;
                curlen = rgt - lft + 1;
            }
            maxlen = rgt - lft + 1;
        }
        return maxlen;
    }
}
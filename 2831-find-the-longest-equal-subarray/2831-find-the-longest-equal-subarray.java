class Solution {
    // sub-array is called equal - if all equal
    // empty one is equal longestEqualSubarray
    // allowed to delete atmost k elements from num
    //  - it could become a subseq then
    // keep track of frequencies and a window range
    // rgt - lft + 1 out of which maxfrq + <rest of elements> 
    // that <rest of elements> should be less than keep
    // if it becomes > k - then shorten the window 
    //    keep track of maxlen 
    public int longestEqualSubarray(List<Integer> nums, int k) {
        Map<Integer,Integer> frqmap = new HashMap<>();
        int n = nums.size(), lft = 0, rgt = 0, maxfrq = 0;
        int maxlen = 0;
        for(rgt = 0; rgt < n; rgt += 1){
            int cand = nums.get(rgt);
            frqmap.put(cand, 1 + frqmap.getOrDefault(cand, 0));
            maxfrq = Math.max(maxfrq, frqmap.get(cand));
            int curlen = rgt - lft + 1;
            if (curlen - maxfrq > k){
                int rolloff = nums.get(lft);
                lft += 1;
                curlen = rgt - lft + 1;
                frqmap.put(rolloff, frqmap.get(rolloff) - 1);
            }
        }
        return maxfrq;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
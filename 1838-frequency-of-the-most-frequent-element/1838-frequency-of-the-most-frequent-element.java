class Solution {
    public int maxFrequency(int[] a, int k) {
        int n = a.length;
        Arrays.sort(a);
        int curlen = 0, maxfrq = 1, rgt = 0, lft = 0;
        long cursum = 0;
        while (rgt < n){
            int tgt = a[rgt];
            cursum += tgt;
            // let us use this element - to make everything before this to tgt
            // to make this the max freq element you have to increase
            // them. curlen * tgt - cursum if that is greater than k
            // since array is sorted, curlen * tgt will be greater than cursum
            // how much greater and can we bridge it with k
            curlen = rgt - lft + 1;
            while (lft <= rgt && 1l * curlen * tgt - cursum > k){
                cursum -= a[lft++];
                curlen = rgt - lft + 1;
            }

            maxfrq = Math.max(maxfrq, curlen);
            rgt += 1;
        }
        return maxfrq;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
class Solution {
    public int minOperations(int[] nums, int x) {
        int total = 0;
        for(int xt: nums)
            total += xt;
        System.out.println("total is " + total);
        if (total == x) return nums.length;
        int tgt = total -x;
        int n = nums.length, lft = 0, rgt = 0;
        int curlen = 0, maxlen = 0;
        int cursum = 0;
        while (rgt < n){
            cursum += nums[rgt];
            if (cursum == tgt){
                curlen = rgt - lft + 1;
                maxlen = Math.max(maxlen, curlen);
            } else if (cursum > tgt){
                while (lft < rgt && cursum > tgt){
                    cursum -= nums[lft];
                    lft += 1;
                }
                if (cursum == tgt){
                    curlen = rgt - lft + 1;
                    maxlen = Math.max(maxlen, curlen);
                }
            }
            rgt += 1;
        }
        if (maxlen > 0)
            return n - maxlen;
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
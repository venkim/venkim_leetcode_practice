class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int lft = 0, rgt = 0;
        int curprod = 1, rslt = 0, n = nums.length;
        for(rgt = 0; rgt < n; rgt += 1){
            curprod = curprod * nums[rgt];
            while (lft <= rgt && curprod >= k){
                curprod = curprod / nums[lft];
                lft += 1;
            }
            
            rslt += (rgt - lft + 1);
        }
        return rslt;   
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
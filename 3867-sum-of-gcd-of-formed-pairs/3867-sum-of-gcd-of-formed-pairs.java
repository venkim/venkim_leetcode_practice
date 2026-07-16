class Solution {
    public long gcdSum(int[] nums) {
        int n = nums.length;
        int[] mx = new int[n];
        int pfxmax = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            pfxmax = Math.max(pfxmax, nums[i]);
            mx[i] = pfxmax;
        }

        int[] pfxgcd = new int[n];
        for(int i = 0; i< n; i++){
            pfxgcd[i] = gcd(nums[i], mx[i]);
        }


        Arrays.sort(pfxgcd);
        //System.out.println("gcdarr is " + Arrays.toString(gcdarr));
       
        int lo = 0, hi = n-1;
        long sum = 0;
        while (lo < hi){
            sum  += gcd(pfxgcd[lo], pfxgcd[hi]);
            
            lo += 1;
            hi -= 1;
        }
        return sum;
    }
    private int gcd(int u, int v){
        if (u > v)
            return gcd(v, u);
        if (u == 0)
            return v;
        return gcd(v % u, u);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
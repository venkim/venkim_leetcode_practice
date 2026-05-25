class Solution {
    public int countKthRoots(int l, int r, int k) {
        if (k == 1) return (r - l + 1);
         int rslt = 0;
         for(int i = 0; i <= r; i++){
            double elem = kthPower(i, k);
            if (elem >= l && elem <= r){
                rslt += 1;
            } 
            if (elem > r)
                break;
         }
         return rslt;
    }
    private double kthPower(int x, int k){
        return Math.pow(x, k);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
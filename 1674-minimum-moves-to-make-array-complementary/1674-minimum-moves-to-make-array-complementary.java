class Solution {
    public int minMoves(int[] a, int limit) {
        int[] delta = new int[2*limit + 2];
        int n = a.length;
        for(int i = 0; i < n/2; i++){
            int min = Math.min(a[i], a[n-1-i]);
            int max = Math.max(a[i], a[n-1-i]);

            delta[2] += 2;
            delta[min + 1] -= 1;
            delta[min + max] -= 1;
            delta[min + max + 1] += 1;
            delta[limit + max + 1] += 1;
        }

        int curops = 0, minops = n;
        for(int compsum = 2; compsum <= 2*limit; compsum += 1){
            curops += delta[compsum];
            minops = Math.min(curops, minops);
        }
        return minops;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
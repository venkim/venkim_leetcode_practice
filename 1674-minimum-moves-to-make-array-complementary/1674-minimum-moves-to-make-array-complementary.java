class Solution {
    public int minMoves(int[] a, int limit) {
        // use the line-sweep algorithm - also called window incr/decr - just start and end
        // every nums[i] less than limit - so 2*limit is the max of any combo sum.
        int[] deltas = new int[2*limit + 2];
        int n = a.length;
        for(int i = 0; i < n/2; i++){
            int comsum = a[i] + a[n-1-i];
            int min = Math.min(a[i], a[n-1-i]);
            int max = Math.max(a[i], a[n-1-i]);
            deltas[2] += 2;
            deltas[min + 1] -= 1;
            deltas[min+max] -= 1;
            deltas[1 + min + max] += 1;
            deltas[limit + max + 1] += 1;
        }
        int minmoves = Integer.MAX_VALUE, curmoves = 0;
        for(int combsum = 2; combsum <= limit * 2; combsum += 1){
            curmoves += deltas[combsum];
            minmoves = Math.min(minmoves, curmoves);
        }
        return minmoves;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
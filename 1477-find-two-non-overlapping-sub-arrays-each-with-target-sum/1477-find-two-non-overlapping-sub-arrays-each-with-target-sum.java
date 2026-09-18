class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        Map<Integer,Integer> summap = new HashMap<>();
        int n = arr.length, sum = 0;;
        summap.put(0, -1);
        for(int i = 0; i < n; i++){
            sum += arr[i];
            summap.put(sum, i);
        }

        int minlensum = Integer.MAX_VALUE, lsize = Integer.MAX_VALUE, rsize = Integer.MAX_VALUE;
        sum = 0;
        for(int i = 0; i < n; i++){
            sum += arr[i];
            if (summap.containsKey(sum - target) ){
                lsize = Math.min(lsize, i - summap.get(sum - target));
            }

            if (lsize != Integer.MAX_VALUE && summap.containsKey(sum + target) ){
                rsize = summap.get(sum + target) - i;
                minlensum = Math.min(lsize + rsize, minlensum);
            }
        }
        if (minlensum == Integer.MAX_VALUE)
            return -1;
        return minlensum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
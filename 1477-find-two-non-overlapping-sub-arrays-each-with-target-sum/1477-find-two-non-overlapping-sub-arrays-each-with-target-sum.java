class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        Map<Integer,Integer> sumMap = new HashMap<>();
        int sum = 0, lsize = Integer.MAX_VALUE, rsize = Integer.MAX_VALUE;
        int rslt = Integer.MAX_VALUE, n = arr.length;
        sumMap.put(0, -1);
        for(int i = 0; i < n; i++){
            sum += arr[i];
            sumMap.put(sum, i);
        }
        
        sum = 0;
        for(int i = 0; i < n; i++){
            sum += arr[i];
            if (sumMap.get(sum - target) != null){
                lsize = Math.min(lsize, i - sumMap.get(sum-target));
            }
            
            // within this loop - now start searching for sum + target
            if (lsize != Integer.MAX_VALUE && sumMap.get(sum+target) != null){
                rslt = Math.min(rslt, lsize + sumMap.get(sum+target) - i);
            }
        }
        
        return  ( (rslt == Integer.MAX_VALUE) ? -1 : rslt );
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
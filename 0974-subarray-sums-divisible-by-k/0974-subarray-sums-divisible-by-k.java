class Solution {
    public int subarraysDivByK(int[] a, int k) {
        Map<Integer,Integer> summap = new HashMap<>();
        int n = a.length, cursum = 0, rslt = 0;
        summap.put(0, 1);
        for(int i = 0; i < n; i++){
            cursum = (cursum + a[i]) % k;
            cursum = (cursum + k) % k;
            if (summap.containsKey(cursum)){
                rslt += summap.get(cursum);
            }
            summap.put(cursum, summap.getOrDefault(cursum, 0) + 1);
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
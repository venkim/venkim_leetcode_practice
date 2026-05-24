class Solution {
    public int subarraySum(int[] nums, int k) {
        // keep sum with its frquency
        Map<Integer,Integer> summap = new HashMap<>();
        // default - sum of 0 there is 1
        summap.put(0, 1);
        int runsum = 0, n = nums.length, rslt = 0;
        for(int i = 0; i < n; i++){
            runsum += nums[i];
            int target = runsum - k;
            if (summap.containsKey(target)){
                rslt += summap.get(target);
            }
            summap.put(runsum, 1 + summap.getOrDefault(runsum, 0));
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
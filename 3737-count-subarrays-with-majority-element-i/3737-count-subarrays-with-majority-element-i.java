class Solution {
    public int countMajoritySubarrays(int[] a, int target) {
        int n = a.length, rslt = 0;
        for(int i = 0; i < n; i++){
            int cnt = 0;
            for(int j = i; j < n; j++){
                cnt += (a[j] == target ? 1 : -1);
                if (cnt > 0){
                    rslt += 1;
                }
            }
        }
        return rslt;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
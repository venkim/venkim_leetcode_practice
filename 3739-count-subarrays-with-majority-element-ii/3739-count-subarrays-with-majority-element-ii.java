class Solution {
    // transform theentire array into +1 or -1
    // by if match target +1, else -1
    // so sum ranges from -n to +n
    // since we cannot have negative indices 
    // maintain a pre array that keeps track from 0 to n*2 + 1
    public long countMajoritySubarrays(int[] a, int target) {
        int n = a.length;
        int[] pre = new int[n*2 + 1];
        pre[n] = 1;
        int cnt = n;    // stands for 0
        long rslt = 0;  // 
        long presum = 0;
        for(int i = 0; i < n; i++){
            if (a[i] == target){
                presum += pre[cnt];
                cnt += 1;
                pre[cnt] += 1;
            } else {
                cnt -= 1;
                presum -= pre[cnt];
                pre[cnt] += 1;
            }
            rslt += presum;
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
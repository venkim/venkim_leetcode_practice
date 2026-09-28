class Solution {
    public int longestSubarray(int[] A, int k) {
        int res = 0, n = A.length;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            Set<Integer> seen = new HashSet<>();
            for (int j = i; j < n; j++) {
                sum = ((sum + A[j]) % k + k) % k;
                seen.add(((A[j] * 2) % k + k) % k) ;
                if (sum == 0 || seen.contains(sum)) {
                    res = Math.max(res, j - i + 1);
                }
            }
        }
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
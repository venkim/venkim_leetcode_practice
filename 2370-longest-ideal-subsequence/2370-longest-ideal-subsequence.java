class Solution {
    public int longestIdealString(String s, int k) {
        int n = s.length(), maxlen = 0;
        int[] dp = new int[26];
        for(int i = 0; i < n; i++){
            char chq = s.charAt(i);
            int alphapos = chq - 'a';
            int curr = 0;
            // since we are dealing with subsequence, it does not matter
            // which position that character was ending it.
            // note the j rangine offset -k to offset + k
            // that is over the characters 
            // if current char is 'm' and k is 2 , k l m n o are the ones that would 
            // be considered - i.e., equivalent offsets would be considered
            // offset simply refers to chq - 'a' (no relationship to i (pos of chq in s)
            // since this has no dependence on the length of the string 
            // the i i.e., the position of that character plays no part
            for(int j = Math.max(0, alphapos - k); j <= Math.min(25, alphapos + k); j++){
                curr = Math.max(dp[j], curr);
            }
            dp[alphapos] = 1 + curr;
            maxlen = Math.max(maxlen, dp[alphapos]);
        }
        return maxlen;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
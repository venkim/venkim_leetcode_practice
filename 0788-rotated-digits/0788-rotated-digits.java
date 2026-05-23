class Solution {
    Map<Integer,Integer> digmap;
    public int rotatedDigits(int n) {
        digmap = new HashMap<>();
        digmap.put(0, 0);
        digmap.put(1, 1);
        digmap.put(2, 5);
        digmap.put(5, 2);
        digmap.put(6, 9);
        digmap.put(9, 6);
        digmap.put(8, 8);


        int rslt = 0;
        int[] dp = new int[1 + n];
        Arrays.fill(dp, -1);
        for(int i = 0; i < 10 && i <= n; i++){
            dp[i] = digmap.getOrDefault(i, -1);
            if (dp[i] == -1 ||dp[i] == i)
                continue;
            rslt += 1;
            
        }
        //System.out.println("rslt is " + rslt + " n")
        for(int i = 10; i <= n; i++){
            int remx = i % 10;
            int quot = i / 10;
            if (dp[remx] == -1 || dp[quot] == -1){
                continue;
            }
            int val = dp[quot]*10 + dp[remx];
            if (val == i){
                dp[i] = val;
                continue;
            }
           
            dp[i] = val ;
            if (dp[i] != -1)
                rslt += 1;
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
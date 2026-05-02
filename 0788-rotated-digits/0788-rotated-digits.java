class Solution {
    Map<Integer,Integer> digmap = new HashMap<>();
    public int rotatedDigits(int n) {
        digmap.put(0, 0);
        digmap.put(1, 1);
        digmap.put(8, 8);

        digmap.put(2, 5);
        digmap.put(5, 2);
        digmap.put(6, 9);
        digmap.put(9, 6);

        int[] dp = new int[1+n];
        Arrays.fill(dp, -1);
        
        int rslt = 0;
        for(int i = 0; i < 10 && i <= n; i++){
            dp[i] = digmap.getOrDefault(i, -1);
            if (dp[i] != -1 && dp[i] != i){
                rslt += 1;
            }
        }

        for(int i = 10; i <= n ; i++){
            int remx = i % 10;
            int quot = i / 10;
            if (dp[remx] == -1 || dp[quot] == -1){
                continue;
            }
            // should not be same number
            if (10*dp[quot] + dp[remx] == i){
                dp[i] = i;
                continue;
            }
            if (dp[remx] != remx || dp[quot] != quot){
                dp[i] = 10*dp[quot] + dp[remx];
                if (dp[i] != -1)
                    rslt += 1;
            }
        }
        return rslt;
    }
}
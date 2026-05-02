class Solution {
    Map<Integer,Integer> digMap;
    public int rotatedDigits(int n) {
        digMap = new HashMap<>();
        digMap.put(0,0);
        digMap.put(1,1);
        
        digMap.put(2,5);
        digMap.put(5,2);
        
        digMap.put(6,9);
        digMap.put(9,6);
        digMap.put(8,8);

        int[] dp = new int[1+n];
        Arrays.fill(dp, -1);
        
        int rslt = 0;
        for(int i = 0; i < 10 && i <= n; i++){
            dp[i] = digMap.getOrDefault(i, -1);
            if (dp[i] != -1 && dp[i] != i){
                rslt++;
            }
        }
        
        for(int i = 10; i <= n; i++){
            int remx = i % 10;
            int quot = i / 10;

            if (dp[remx] == -1 || dp[quot] == -1){
                continue;
            }

            if (10*dp[quot] + dp[remx] == i){
                // did not work for this number, but for future numbers
                // with this quotient - it is set to itself without incrementing rslt.
                dp[i] = i;
                continue;
            }
            if (dp[remx] != remx || dp[quot] != quot){
                dp[i] = dp[quot]*10 + dp[remx];
  
                if (dp[i] != -1)
                    rslt++;
            }
        }
        return rslt;
    }
}
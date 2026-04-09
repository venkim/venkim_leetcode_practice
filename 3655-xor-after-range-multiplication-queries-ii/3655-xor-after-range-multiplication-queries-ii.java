class Solution {
    private static final int MOD = (int)(1e9+7);
    public int xorAfterQueries(int[] nums, int[][] queries) {
        int n = nums.length;
        int T = (int) Math.sqrt(n);
        List<List<int[]>> groups = new ArrayList<>(T);
        for(int i = 0;i < T; i++){
            groups.add(new ArrayList<>());
        }

        for(int[] qry: queries){
            int xlft = qry[0];
            int xrgt = qry[1];
            int advk = qry[2];
            int xval = qry[3];

            if (advk < T){
                groups.get(advk).add(new int[]{xlft,xrgt,xval});
            } else {
                for(int i = xlft; i <= xrgt; i += advk){
                    nums[i] = (int)( (1l*nums[i]*xval) % MOD );
                }
            }
        }

        long[] dif = new long[n + T];
        for(int k = 1; k < T; k++){
            if (groups.get(k).isEmpty())
                continue;
            Arrays.fill(dif, 1);
            for(int[] qry: groups.get(k)){
                int lft = qry[0];
                int rgt = qry[1];
                int val = qry[2];
                // multiply start position
                dif[lft] = (dif[lft] * val) % MOD;

                // cancel the mult using mod inverse
                int steps = (rgt - lft)/k;
                int next = lft + (steps + 1)*k;
                if (next < n){
                    dif[next] = (dif[next] * modInv(val)) % MOD;
                }                
            }
            // Propagate the multipliers
            for(int i = 0; i < n; i++){
                if (i >= k){
                    dif[i] = (dif[i] * dif[i-k]) % MOD;
                }
                nums[i] = (int)((1L*nums[i]*dif[i]) % MOD);
            }
        }
        int rslt = 0;
        for(int num : nums){
            rslt = rslt ^ num;
        }
        return rslt;
    }

    private long modInv(long n){
        return power(n , MOD - 2);
    }
    private long power(long base, long exp){
        base = (base % MOD);
        if (exp == 0) return 1;
        if (exp == 1) return base;
        
        long prod = base;
        long rslt = 1;
        while (exp > 0){
            if (exp % 2 == 1){
                rslt = (rslt * prod) % MOD;
            }
            prod = (prod * prod) % MOD;
            exp = exp >> 1;
        }
        return rslt;
    }
}
class Solution {
    private static final int MOD = (int)(1e9+7);
    public int xorAfterQueries(int[] nums, int[][] queries) {
        int n = nums.length;
        int T = (int) Math.sqrt(n);
        Map<Integer, List<int[]>> groupmap = new HashMap<>();
        
        for(int[] qry: queries){
            int xlft = qry[0];
            int xrgt = qry[1];
            int advk = qry[2];
            int xval = qry[3];
            if (advk < T){
                groupmap.putIfAbsent(advk, new ArrayList<>());
                groupmap.get(advk).add(new int[]{xlft, xrgt, xval});
            } else {
                for(int idx = xlft; idx <= xrgt ; idx += advk){
                    nums[idx] = (int)( (1l*nums[idx] * xval) % MOD );
                }
            }
        }

        long[] dif = new long[n + T];
        for(int k = 1; k < T; k += 1){
            if (!groupmap.containsKey(k)) continue;
            
            Arrays.fill(dif, 1);
            for(int[] qry: groupmap.get(k)){
                int lft = qry[0];
                int rgt = qry[1];
                int val = qry[2];
                // multiply start posn
                dif[lft] = (dif[lft] * val)  % MOD;

                // cancel the multiplication using mod inverse
                int steps = (rgt - lft)/k;
                int next = lft + (1 + steps)*k;
                if (next < n){
                    dif[next] = (dif[next] * modinv(val)) % MOD;
                }
            }
        

            // now propagate hte multipliers
            for(int i = 0; i < n; i++){
                if (i >= k){
                    dif[i] = (dif[i] * dif[i-k]) % MOD;
                }
                nums[i] = (int)( (1l*nums[i] * dif[i]) % MOD);
            }
        }

        int rslt = 0;
        for(int num : nums){
            rslt = rslt ^ num;
        }
        return rslt;
    }
    private long modinv(long u){
        return mypow(u, MOD-2);
    }
    private long mypow(long u, long exp){
        u = (u % MOD);
        if (exp == 0) return 1;
        if (exp == 1) return u;
        long prod = 1;
        long mult = u;
        while (exp > 0){
            if (exp % 2 == 1){
                prod = (prod * mult) % MOD;
            }
            mult = (mult * mult) % MOD;
            exp = exp >> 1;
        }
        return prod;
    }
}
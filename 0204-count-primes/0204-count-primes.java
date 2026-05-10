class Solution {
    public int countPrimes(int n) {
        if (n <= 1) return 0;
        boolean[] primes = new boolean[1+n];
        Arrays.fill(primes, true);
        primes[1] = false;

        for(int i = 2; i <= n; i++){
            if (primes[i]){
                // we want to mark 2 * i, 3 *i, 4 * i etc., as non primes
                for(int j = 2; j*i <= n; j += 1){
                    primes[j*i] = false;
                }
            }
        }
        int rslt = 0;
        for(int i = 2; i < n; i++){
            if (primes[i])
                rslt += 1;
        }
        return rslt;
    }
}
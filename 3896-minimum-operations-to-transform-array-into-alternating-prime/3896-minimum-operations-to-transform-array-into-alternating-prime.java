class Solution {
    private static final int max = (int)(1e5 + 200);
    public int minOperations(int[] a) {
        
        //System.out.println("max is " + max);
        boolean[] primes = new boolean[max];
        //System.out.println("max is " + max);
        popPrimes(primes);
        //System.out.println("primes length is " + primes.length);

        int n = a.length, rslt = 0;
        for(int i = 0; i < n; i++){
            int elem = a[i];
            if (i % 2 == 0){
                if (primes[elem]){
                    continue;
                }
                while (!primes[elem]){
                    elem += 1;
                    rslt += 1;
                }
            } else {
                //System.out.println("elem is " + elem);
                if (!primes[elem])
                    continue;
                while (primes[elem]){
                    elem += 1;
                    rslt += 1;
                }
            }
        }
        return rslt;
    }
    private void popPrimes(boolean[] primes){
        Arrays.fill(primes, true);
        primes[1] = false;
        
        for(int i = 2 ; i < (int)(Math.sqrt(max) + 1); i++){
            if (primes[i]){
                for(int j = i * i; j < max - 1; j += i){
                    primes[(int)j] = false;
                }
            }
        }

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
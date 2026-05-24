class Solution {
    public int minOperations(int[] a) {
        int n = a.length, rslt = 0;
        for(int i = 0; i < n; i++){
            if (i % 2 == 0){
                if (isPrime(a[i])){
                    continue;
                } else {
                    int cand = a[i] + 1;
                    rslt += 1;
                    while (!isPrime(cand)){
                        cand += 1;
                        rslt += 1;
                    }
                }
            } else {
                if (isPrime(a[i])){
                    if (a[i] == 2){
                        rslt += 2;
                    } else {
                        rslt += 1;
                    }
                }
            }
        }
        return rslt;
    }
    private boolean isPrime(int u){
        if (u == 1) return false;
        if (u == 2 || u == 3) return true;
        int factors = 0;
        for(int fac = 2; fac <= (int)Math.sqrt(u); fac += 1){
            if (u % fac == 0){
                return false;
            }
        }
        return true;
    }
    
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
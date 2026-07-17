class Solution {
    public int gcdOfOddEvenSums(int n) {
        int sumOdd = getSumOdd(n);
        int sumEve = getSumEve(n);
        // System.out.println("sumodd is " + sumOdd + " sum even = " + sumEve);
        return gcd(sumOdd, sumEve);
    }
    private int getSumOdd(int u){
        int sum = 0, incr = 1;
        for(int i = 1; i <= u; i++){
            sum = sum + incr;
            incr += 2;
        }
        return sum;
    }
    private int getSumEve(int u){
        int sum = 0, incr = 2;
        for(int i = 1; i <= u; i++){
            sum += incr;
            incr += 2;
        }
        return sum;
    }
    private int gcd(int u, int v){
        if (u > v) return gcd(v, u);
        if (u == 0) return v;
        return gcd(v % u, u);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
class Solution {
    public long countCommas(long n) {
        if (n < 1000) return 0;
        long sta = 1000, end = sta*10 - 1;
        long num = 0, numcommas = 0, totcommas = 0;
        int numdigs = 3;
        while (sta < end){
            if (n < end){
                num = n - sta + 1;
            } else {
                num = end - sta + 1;
            }
            // System.out.println("num = " + num + " sta = " +sta + " end = " + end);
            if (numdigs % 3 == 0){
                numcommas += 1;
            }
            totcommas += numcommas * num;
            if (n < end) break;
            sta = end + 1;
            end = sta * 10 - 1;
            numdigs += 1;
        }
        return totcommas;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
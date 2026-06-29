class Solution {
    public int numOfStrings(String[] patterns, String word) {
        int rslt = 0;
        for(String x: patterns){
            if (word.indexOf(x) != -1)
                rslt += 1;
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
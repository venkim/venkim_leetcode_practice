class Solution {
    public String[] largestString(int[] nums) {
        long[] convert = new long[26];
        long base = 1;

        for(int i = 0; i < 26; i++){
            convert[i] = base;
            base *= 2;
        }

        List<String> res = new ArrayList<>();
        for(int n : nums){
            StringBuilder sb = new StringBuilder();
            while (n > 0){
                int i = 25;
                while (convert[i] > n){
                    i -= 1;
                }
                sb.append( (char) ('a' + i));
                n -= convert[i];
            }
            res.add(sb.toString());
        }

        return res.toArray(String[]::new);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
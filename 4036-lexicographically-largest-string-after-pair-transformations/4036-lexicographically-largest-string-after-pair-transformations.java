class Solution {
    public String[] largestString(int[] nums) {
        long[] convert = new long[26];
        long base = 1;

        for(int i = 0; i < 26; i++){
            convert[i] = base;
            base = base*2;
        }

        int n = nums.length;
        String[] rslt = new String[n];
        for(int i = 0; i < n; i++){
            StringBuilder sb = new StringBuilder();
            int curr = nums[i];
            while (curr > 0){
                int idx = 25;
                while (convert[idx] > curr){
                    idx -= 1;
                }
                sb.append( (char)(idx + 'a') );
                curr -= convert[idx];
            }
            rslt[i] = sb.toString();
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
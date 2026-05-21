class Solution {
    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        Set<Integer> pfxset1 = new HashSet<>();
        for(int x: arr1){
            while (x > 0){
                pfxset1.add(x);
                x = x / 10;
            }
        }

        int rslt = 0;
        for(int x: arr2){
            while (x > 0){
                if (pfxset1.contains(x)){
                    rslt = Math.max(rslt, getCountDigits(x));
                }
                x = x/10;
            }
        }
        return rslt;
    }
    private int getCountDigits(int x){
        int rslt = 0;
        while (x > 0){
            x = x/10;
            rslt += 1;
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
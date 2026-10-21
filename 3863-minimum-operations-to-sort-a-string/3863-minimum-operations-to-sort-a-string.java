class Solution {
    public int minOperations(String s) {
        int n = s.length();

        char[] s1 = s.toCharArray();
        char[] s2 = s.toCharArray();

        Arrays.sort(s1, 0, n-1);
        Arrays.sort(s2, 1, n);

        if (isSorted(s.toCharArray())) 
            return 0;

        if (isSorted(s1) || isSorted(s2))
            return 1;
        
        if (s1[n-1] >= s1[0]) return 2;
        if (s2[0] <= s2[n-1]) return 2;

        if (n > 2) return 3;
        return -1;
    }
    private boolean isSorted(char[] t){
        int n = t.length;
        for(int i = 1; i < n; i++){
            if (t[i-1]  > t[i]){
                return false;
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
class Solution {
    public boolean canTransform(String start, String end) {
        int n = start.length();
        // count x in start end 
        int count = 0;
        for(int i = 0;i < n; i++){
            if (start.charAt(i) == 'X')
                count += 1;
            if (end.charAt(i) == 'X')
                count -= 1;
        }
        if (count != 0) return false;

        int i = 0, j = 0;
        while ( i < n && j < n){
            while (i < n && start.charAt(i) == 'X')
                i += 1;
            while (j < n && end.charAt(j) == 'X')
                j += 1;
            if (i == n || j == n)
                return (i == n && j == n);

            if (start.charAt(i) != end.charAt(j))
                return false;
            if (start.charAt(i) == 'L' && i < j)
                return false;
            if (start.charAt(i) == 'R' && i > j)
                return false;
            
            i += 1;
            j += 1;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
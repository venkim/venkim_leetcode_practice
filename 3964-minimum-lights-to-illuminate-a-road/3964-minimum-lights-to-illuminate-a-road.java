class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];
        for(int i = 0; i < n; i++){
            if (lights[i] > 0){
                int lft = Math.max(0, i - lights[i]);
                int rgt = Math.min(n-1, i + lights[i]);
                diff[lft] += 1;
                if (rgt + 1 < n)
                    diff[rgt + 1] -= 1;
            }
        }

        for(int i = 1; i < n; i++)
            diff[i] = diff[i] + diff[i-1];
        
        int rslt = 0;
        for(int i = 0; i < n; i++){
            if (lights[i] == 0 && diff[i] == 0){
                rslt += 1;
                diff[i] = 1;
                if (i + 1 < n)
                    diff[i+1] = 1;
                if (i + 2 < n)
                    diff[i+2] = 1;
            }
        }
        return rslt;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
class Solution {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        Arrays.sort(asteroids);
        int n = asteroids.length;
        if (mass < asteroids[0])    
            return false;
        
        long curmass = mass + asteroids[0];
        for(int i = 1; i < n; i++){
            if (curmass < asteroids[i]){
                return false;
            } else {
                curmass += asteroids[i];
            }
        }
        return true;   
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
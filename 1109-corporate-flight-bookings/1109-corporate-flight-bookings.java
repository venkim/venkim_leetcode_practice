class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] cumskull = new int[n+1];
        for(int[] bkng: bookings){
            int lft = bkng[0];
            int rgt = bkng[1];
            int nseats = bkng[2];
            cumskull[lft] += nseats;
            if (rgt != n){
                cumskull[rgt + 1] -= nseats;
            }
        }

        for(int i = 1; i <= n; i++){
            cumskull[i] += cumskull[i-1];
        }

        int[] rslt = new int[n];
        for(int i = 0; i < n; i++){
            rslt[i] = cumskull[i+1];
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
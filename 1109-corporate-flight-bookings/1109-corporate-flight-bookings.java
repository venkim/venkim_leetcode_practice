class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int bklen = bookings.length;
        int[] flightInterval = new int[1+n];
        for(int[] booking: bookings){
            int sta = booking[0];
            int end = booking[1];
            int seats = booking[2];
            flightInterval[sta] += seats;
            if (end != n){
                flightInterval[end + 1] -= seats;
            }
        }
        for(int i = 1; i <= n; i++){
            flightInterval[i] += flightInterval[i-1];
        }
        int[] seats = new int[n];
        for(int i = 1; i <= n; i++){
            seats[i-1] = flightInterval[i];
        }
        return seats;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
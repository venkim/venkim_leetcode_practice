class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        Map<Integer,Integer> flight2Seats = new HashMap<>();
        for(int i = 1; i <= n; i++){
            flight2Seats.put(i, 0);
        }

        for(int[] book: bookings){
            int from = book[0];
            int toxx = book[1];
            int numseats = book[2];
            for (int i = from ; i <= toxx; i++){
                flight2Seats.put(i, numseats + flight2Seats.getOrDefault(i, 0));
            }
        }
        int[] rslt = new int[flight2Seats.size()];
        
        for(int idx = 1; idx <= n; idx += 1){
            rslt[idx - 1] = flight2Seats.get(idx);
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
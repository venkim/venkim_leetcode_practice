class RecentCounter {
    int[] tstamp;
    int[] count;
    static final int SIZE = 3001;

    public RecentCounter() {
        tstamp = new int[SIZE];
        count  = new int[SIZE];
    }

    public int ping(int t) {
        int idx = t % SIZE;

        // store this timestamp
        // guaranteed that each call comes with increasing t
        tstamp[idx] = t;
        count[idx]  = 1;

        // count all slots whose stored timestamp falls in [t-3000, t]
        int total = 0;
        for (int i = 0; i < SIZE; i++) {
            if (tstamp[i] >= t - 3000 && tstamp[i] <= t) {
                total += count[i];
            }
        }
        return total;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
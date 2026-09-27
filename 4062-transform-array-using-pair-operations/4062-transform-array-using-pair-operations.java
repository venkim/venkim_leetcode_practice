class Solution {
    public boolean canTransform(int[] source, int[] target) {
        long srcsum = 0, tgtsum = 0;
        for(int x: source)
            srcsum += 1L*x;
        for(int y: target)
            tgtsum += 1L*y;
        return srcsum == tgtsum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
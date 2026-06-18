class Solution {
    public double angleClock(int hour, int minutes) {
        hour = hour % 12;
        double hourAngle = (hour*1.0 + 1.0*minutes/60) * 30;
        double minuteAngle = 360 *( (minutes*1.0) / (60*1.0) );
        double absDiff = Math.abs(minuteAngle - hourAngle);
        return Math.min(absDiff, 360 - absDiff);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
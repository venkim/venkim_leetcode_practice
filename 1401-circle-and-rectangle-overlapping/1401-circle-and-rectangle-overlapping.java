class Solution {
    public boolean checkOverlap(int radius, int xCenter, int yCenter, int x1, int y1, int x2, int y2) {
        int closeX = xCenter, closeY = yCenter;
        if (xCenter < x1){
            closeX = x1;
        } else if (xCenter > x2){
            closeX = x2;
        }
        if (yCenter < y1){
            closeY = y1;
        } else if (yCenter > y2){
            closeY = y2;
        }
        int dx = Math.abs(xCenter - closeX);
        int dy = Math.abs(yCenter - closeY);

        int distsq = dx*dx + dy*dy;
        if (distsq <= radius*radius)
            return true;
        
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
class Solution {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        int xbotlft1 = rec1[0];
        int ybotlft1 = rec1[1];
        int xtoprgt1 = rec1[2];
        int ytoprgt1 = rec1[3];

        int xbotlft2 = rec2[0];
        int ybotlft2 = rec2[1];
        int xtoprgt2 = rec2[2];
        int ytoprgt2 = rec2[3];

        int XlftMax = Math.max(xbotlft1, xbotlft2);
        int XrgtMin = Math.min(xtoprgt1, xtoprgt2);

        int YlftMax = Math.max(ybotlft1, ybotlft2);
        int YrgtMin = Math.min(ytoprgt1, ytoprgt2);


        return (XlftMax < XrgtMin && YlftMax < YrgtMin);

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
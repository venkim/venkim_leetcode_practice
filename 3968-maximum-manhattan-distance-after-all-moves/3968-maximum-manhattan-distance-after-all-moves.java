class Solution {
    private static final char UPX = 'U';
    private static final char DNX = 'D';
    private static final char LFT = 'L';
    private static final char RGT = 'R';
    private static final char USCORE = '_';
    public int maxDistance(String moves) {
        int lft = 0, upx = 0, uscore = 0;
        for(char move: moves.toCharArray()){
            switch (move){
                case UPX : 
                    upx += 1;
                    break;
                case DNX : 
                    upx -= 1;
                    break;
                case LFT : 
                    lft += 1;
                    break;
                case RGT :
                    lft -= 1;
                    break;
                case USCORE :
                    uscore += 1;

            }
        }
        int rslt = 0;
        
        rslt = Math.max(rslt, lft + uscore + upx);
        
        rslt = Math.max(rslt, Math.abs(lft) + uscore + upx);
        rslt = Math.max(rslt, Math.abs(upx) + uscore + lft);
        rslt = Math.max(rslt, Math.abs(upx) + Math.abs(lft) + uscore);
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
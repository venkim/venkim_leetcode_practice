class Solution {
    public int binaryGap(int n) {
        int fstone = -1, scdone = -1;
        int pos = 0, curgap = 0, maxgap = 0;
        while (n > 0){
            int rem = n % 2;
            if (rem == 1){
                if (fstone == -1){
                    fstone = pos;
                } else if (scdone == -1){
                    scdone = pos;
                    curgap = scdone - fstone;
                } else {
                    fstone = scdone;
                    scdone = pos;
                    curgap = scdone - fstone;
                }
            }
            maxgap = Math.max(maxgap, curgap);
            pos += 1; 
            n >>= 1;
        }
        return maxgap;
    }
}
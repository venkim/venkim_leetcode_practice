class Solution {
    public int minOperations(int n) {
        int rslt = 0, minsteps = n;
        while (n != 0){
            int loidx = (int)(Math.floor( Math.log(n) / Math.log(2) ));
            int hiidx = (int)(Math.ceil( Math.log(n) / Math.log(2) ));

            int lodiff = n - (int)Math.pow(2, loidx);
            int hidiff = (int)Math.pow(2, hiidx) - n;
            if (lodiff < hidiff){
                n = lodiff;
            } else {
                n = hidiff;
            }
            rslt += 1;
            System.out.println("lodiff = " + lodiff + " hidiff = " + hidiff + " n = " + n + " rslt = " + rslt);
        }
        return Math.min(minsteps, rslt);
    }
    private int getLo(int n){
        int rslt = 0;
        while (n > 1){
            n >>= 1;
            rslt += 1;
        }
        return rslt;
    }
    private int getHi(int n){
        int rslt = 0;
        int temp = n;
        while (n > 1){
            n >>= 1;
            rslt += 1;
        }
        if ((1 << rslt) < n){
            rslt += 1;
        } 
        return rslt;
    }

}
class Solution {
    public int minOperations(int n) {
        int rslt = 0;
        while (n > 0){
            int floridx = getFloor2(n);
            int ceilidx = getCeilx2(n);
            //System.out.println("floridx = " + floridx + " ceilidx = " + ceilidx);
            int florpwr = (1 << floridx);
            int ceilpwr = (1 << ceilidx);
            //System.out.println("florpwr = " + florpwr + " ceilpwr = " + ceilpwr);
            
            if (n - florpwr < ceilpwr - n){
                n = n - florpwr;
            } else {
                n = ceilpwr - n;
            }
            rslt += 1;
        }
        return rslt;
    }
    private int getFloor2(int u){
        int rslt = 0;
        while (u > 1){
            u = u >> 1;
            rslt += 1;
        }
        return rslt;
    }
    private int getCeilx2(int u){
        int rslt = 0;
        int temp = u;
        while (u > 1){
            u = u >> 1;
            rslt += 1;
        }
        //System.out.println(" 1 << rslt is " + (1 << rslt));
        if ( (1 << rslt) < temp)
            return rslt + 1;
        return rslt; 

    }
}
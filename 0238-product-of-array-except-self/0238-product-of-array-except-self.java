class Solution {
    public int[] productExceptSelf(int[] a) {
        int n = a.length;
        int[] lft = new int[n];
        lft[0] = 1;
        for(int i = 1; i < n; i++){
            lft[i] = lft[i-1] * a[i-1];
        }
        // now each lft has all the left productExceptSelf
        int[] rslt = new int[n];
        int rgtprod = 1;
        for(int i = n-1; i >= 0; i--){
            rslt[i] = rgtprod * lft[i];
            // setup rgtprod for next element
            rgtprod = rgtprod * a[i];
        }
        return rslt;
    }
}
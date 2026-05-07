class Solution {
    public int maxProduct(int[] a) {
        int n = a.length;
        int minprod = a[0],maxprod = a[0], rslt = maxprod;
        for(int rgt = 1; rgt < n; rgt++){
            int elem = a[rgt];
            // you have to save the earlier min or max because
            // you will be changing one of the min or max depending on the order
            // and if you dont save it - you will have wrong results.
            int savmin = minprod;
            int savmax = maxprod;
            // due to ZERO or negative numbers we have to multiply 
            // the previous min with elem - or otherwise you will accumulate
            // across a ZERO or across a negative number
            minprod = Math.min(savmax*elem, Math.min(elem, elem*savmin));
            maxprod = Math.max(savmax*elem, Math.max(elem, elem*savmin));

            rslt = Math.max(rslt, Math.max(maxprod, minprod));
        }
        return rslt;
    }
}
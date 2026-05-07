class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int maxprod = nums[0], minprod = nums[0];
        int rslt = maxprod;
        for(int i = 1; i < n; i++){
            int elem = nums[i];
            int savmin = minprod;
            int savmax = maxprod;

            maxprod = Math.max(elem, Math.max(elem*savmin, elem*savmax));
            minprod = Math.min(elem, Math.min(elem*savmin, elem*savmax));
            rslt = Math.max(rslt, maxprod);
        }
        return rslt;
    }
}
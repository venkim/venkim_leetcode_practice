class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int minprod = nums[0], maxprod = nums[0];
        int rslt = maxprod;
        for(int i = 1; i < n; i++){
            int elem = nums[i];
            int savmin = minprod;
            int savmax = maxprod;

            int temp_max = Math.max(elem, 
                        Math.max(savmax*elem, savmin*elem));
            int temp_min = Math.min(elem,
                        Math.min(savmax*elem, savmin*elem));
            minprod = temp_min;
            maxprod = temp_max;
            rslt = Math.max(rslt, maxprod);
        }
        return rslt;
    }
}
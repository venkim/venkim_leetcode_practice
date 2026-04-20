class Solution {
    public int maxDistance(int[] colors) {
        int n = colors.length;
        int rslt = 0;
        // if you find i and j that is not at the end
        // you can always extend one further to left or right
        int lo = 0, hi = n -1;
        while (lo < hi){
            if (colors[lo] != colors[hi]){
                rslt = Math.max(rslt, hi - lo);
                break;
            } else {
                hi -= 1;
            }
        }

        lo = 0;
        hi = n - 1;
        while (lo < hi){
            if (colors[lo] != colors[hi]){
                rslt = Math.max(rslt, hi - lo);
                break;
            } else {
                lo += 1;
            }
        }
        return rslt;
        
    }
}
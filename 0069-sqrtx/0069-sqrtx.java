class Solution {
    public int mySqrt(int x) {
        long lo = 0, hi = x;
        long rslt = 1;
        while (lo <= hi){
            long mid = lo + (hi - lo)/2;
            if (mid * mid == x){
                rslt = mid;
                break;
            } else if (mid * mid < x){
                lo = mid + 1;
                rslt = mid;
            } else {
                hi = mid - 1;
            }
        }
        return (int)rslt;
    }
}
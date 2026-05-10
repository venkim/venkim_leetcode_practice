class Solution {
    public int searchInsert(int[] a, int target) {
        int n = a.length;
        int lo = 0, hi = n-1, rslt = -1;
        if (target < a[0]){
            return 0;
        } else if (a[n-1] < target){
            return n;
        }
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (a[mid] == target){
                return mid;
            } else if (a[mid] < target){
                rslt = mid + 1;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return rslt;
    }
}
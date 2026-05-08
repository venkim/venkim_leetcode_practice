class Solution {
    public int singleNonDuplicate(int[] a) {
        // 0   1
        // eq  eq  
        int n = a.length;
        int lo = 0, hi = n -1, rslt = n-1;
        while (lo < hi){
            int mid = lo + (hi - lo)/2;
            if (mid % 2 == 0){
                if (a[mid] == a[mid+1]){
                    lo = mid + 2;
                } else {
                    rslt = mid;
                    hi = mid - 1;
                }
            } else {
                // odd element
                if (a[mid-1] == a[mid]){
                    lo = mid + 1;
                } else {
                    rslt = mid - 1;
                    hi = mid;
                }
            }
        }
        return a[rslt];
    }
}
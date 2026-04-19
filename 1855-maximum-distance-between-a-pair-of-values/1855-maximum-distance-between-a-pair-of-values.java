class Solution {
    public int maxDistance(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int rslt = 0;
        for(int i = 0; i < m; i += 1){
            int x = nums1[i];
            int jidx = binsearch(nums2, i, x);
            rslt = Math.max(rslt, jidx - i);
        }
        return rslt;
    }
    private int binsearch(int[] nums2, int idx, int xval){
        int lo = idx , hi = nums2.length -1;
        int rslt = lo;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (xval <= nums2[mid]){
                rslt = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return rslt;
    }
}
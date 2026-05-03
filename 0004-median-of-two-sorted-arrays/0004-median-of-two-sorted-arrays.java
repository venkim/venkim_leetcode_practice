class Solution {
    int m, n;
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        this.m = nums1.length;
        this.n = nums2.length;
        int total = m + n;
        if (total % 2 == 1){
            return findkth(nums1, 0, m-1, nums2, 0, n-1, total / 2);
        } else {
            int a = findkth(nums1, 0, m-1, nums2, 0, n-1, total/2 - 1);
            int b = findkth(nums1, 0, m-1, nums2, 0, n-1, total/2);
            return (a + b)/2.0;
        }
    }
    private int findkth(int[] a, int alo, int ahi, int[] b, int blo, int bhi, int k){
        if (alo > ahi){
            return b[k - alo];
        }
        if (blo > bhi){
            return a[k - blo];
        }
        int midaidx = alo + (ahi - alo)/2;
        int midbidx = blo + (bhi - blo)/2;
        if (k <= midaidx + midbidx){
            // drop on the high side
            if (a[midaidx] < b[midbidx]){
                return findkth(a, alo, ahi, b, blo, midbidx -1, k);
            } else {
                return findkth(a, alo, midaidx - 1, b, blo, bhi, k);
            }
        } else {
            // drop on the lo side
            if (a[midaidx] < b[midbidx]){
                return findkth(a, midaidx + 1, ahi, b, blo, bhi, k);
            } else {
                return findkth(a, alo, ahi, b, midbidx + 1, bhi, k);
            }
        }
    }
}
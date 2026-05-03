class Solution {
    int m, n;
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        this.m = nums1.length;
        this.n = nums2.length;

        int total = m + n;
        if (total % 2 == 1){
            return 1.0 *findKth(nums1, 0, m-1, nums2, 0, n-1, total/2);
        } else {
            int a = findKth(nums1, 0, m-1, nums2, 0, n-1, total/2 - 1);
            int b = findKth(nums1, 0, m-1, nums2, 0, n-1, total/2);
            return (1.0*a + 1.0*b)/2.0;
        }
    }
    private int findKth(int[] nums1, int alo, int ahi, 
                        int[] nums2, int blo, int bhi, int k){
        if (alo > ahi){
            return nums2[k - alo];
        }
        if (blo > bhi){
            return nums1[k - blo];
        }
        int midaidx = (alo + ahi)/2;
        int midbidx = (blo + bhi)/2;

        if (k <= midaidx + midbidx){
            // it is on the left side
            if (nums1[midaidx] < nums2[midbidx]){
                // skip the high b side
                return findKth(nums1, alo, ahi,
                    nums2, blo, midbidx - 1, k);
            } else {
                return findKth(nums1, alo, midaidx - 1,
                    nums2, blo, bhi, k);
            }
        } else {
            // it is on the right side - so drop the left side
            if (nums1[midaidx] < nums2[midbidx]){
                return findKth(nums1, midaidx + 1, ahi,
                    nums2, blo, bhi, k);
            } else {
                return findKth(nums1, alo, ahi,
                    nums2, midbidx + 1, bhi, k);
            }
        }
    }
}
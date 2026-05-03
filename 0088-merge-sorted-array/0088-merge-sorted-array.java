class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int total = nums1.length;

        int idx = total - 1;
        int idx1 = m-1, idx2 = n-1;
        while (idx1 >= 0 && idx2 >= 0){
            if (nums1[idx1] > nums2[idx2]){
                nums1[idx] = nums1[idx1];
                idx--;
                idx1--;
            } else {
                nums1[idx] = nums2[idx2];
                idx--;
                idx2--;
            }
        }
        while (idx2 >= 0){
            nums1[idx] = nums2[idx2];
            idx -= 1;
            idx2 -= 1;
        }
        while (idx1 >= 0){
            nums1[idx] = nums1[idx1];
            idx -= 1;
            idx1 -= 1;
        }
    }
}
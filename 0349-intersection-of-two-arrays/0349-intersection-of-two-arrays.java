class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        Set<Integer> rslt = new HashSet<>();
        int idx1 = 0, idx2 = 0;
        int n1 = nums1.length, n2 = nums2.length;
        while (idx1 < n1 && idx2 < n2){
            if (nums1[idx1] == nums2[idx2]){
                rslt.add(nums1[idx1]);
                idx1 += 1;
                idx2 += 1;
            } else if (nums1[idx1] < nums2[idx2]){
                idx1 += 1;
            } else {
                idx2 += 1;
            }
        }

        int[] res = new int[rslt.size()];
        int i = 0;
        for(int x: rslt){
            res[i++] = x; 
        }
        return res;
    }
}
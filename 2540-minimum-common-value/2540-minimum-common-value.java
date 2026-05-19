class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int i = 0, j = 0;
        while (i < m && j < n){
            int a = nums1[i];
            int b = nums2[j];
            if (a == b){
                return a;
            } else if (a < b){
                while (i < m && nums1[i] < b){
                    i++;
                }
            } else if (b < a){
                while (j < n && nums2[j] < a){
                    j++;
                }
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
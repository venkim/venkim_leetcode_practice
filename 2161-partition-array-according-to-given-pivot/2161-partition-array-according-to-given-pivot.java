class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int numless = 0, numeq = 0, n = nums.length;
        for(int i = 0; i < n; i++){
            int elem = nums[i];
            if (elem < pivot){
                numless += 1;
            } else if (elem == pivot){
                numeq += 1;
            }
        }
        int[] rslt = new int[n];
        int idx1 = 0, idx2 = numless, idx3 = numless + numeq;
        for(int i = 0; i < n; i++){
            int elem = nums[i];
            System.out.println("i = " + i + " elem = " + elem);
            if (elem < pivot){
                rslt[idx1] = elem;
                idx1 += 1;
            } else if (elem == pivot){
                rslt[idx2] = elem;
                idx2 += 1;
            } else {
                rslt[idx3] = elem;
                idx3 += 1;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
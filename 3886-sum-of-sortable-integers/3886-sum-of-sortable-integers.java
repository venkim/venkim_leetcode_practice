class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        List<Integer> factors = new ArrayList<>();
        for(int x = 1; x * x <= n; x += 1){
            if (n % x == 0){
                factors.add(x);
                if (x != n/x)
                    factors.add(n / x);
            }
        }

        int[] tgt = nums.clone();
        Arrays.sort(tgt);

        int rslt = 0;
        for(int d : factors){
            boolean allGood = true;
            for(int lft = 0; lft < n; lft += d){
                int rgt = lft + d - 1;
                int[] sub1 = Arrays.copyOfRange(nums, lft, rgt + 1);
                int[] sub2 = Arrays.copyOfRange(tgt, lft, rgt + 1);
                if (!checkEqual(sub1, sub2)){
                    allGood = false;
                    break;
                }
            }
            if (allGood){
                rslt += d;
            }
        }
        return rslt;
    }
    private boolean checkEqual(int[] nums1, int[] nums2){
        int len = nums1.length;
        for(int i = 0; i < len - 1; i++){
            if (nums1[i] > nums1[i+1]){
                int[] rotated = new int[len];
                System.arraycopy(nums1, i + 1, rotated, 0, len - i - 1);
                System.arraycopy(nums1, 0, rotated, len - i - 1, i + 1);
                return Arrays.equals(rotated, nums2);
            }
        }
        return Arrays.equals(nums1,nums2);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
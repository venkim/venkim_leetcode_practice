class Solution {
    // you want next perm 
    // want to switch the smallest number higher than current one
    // work from backwards until you find a number smaller than 
    // the ones i the back i.e.,    7   6   3   6  4  2 
    // then you want 7  6  4  2  3  6
    //  so find the point where the first number is drop (chg pt)
    //  then find from back the first number greater than that
    //       3 2 1 
    //      if chgpt is 0 or -1 - reverse whole
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int chgpt = n-2;
        while (chgpt >= 0 && nums[chgpt] >= nums[1+chgpt])
            chgpt -= 1;
        
        if (chgpt < 0){
            reverse(nums, 0, n-1);
            return;
        }

        int swppt = n-1;
        while (swppt >= 0 && nums[swppt] <= nums[chgpt]){
            swppt -= 1;
        }
        swap(nums, swppt, chgpt);
        //System.out.println("swppt = " + swppt);
        //System.out.println("chgpt = " + chgpt);
        reverse(nums, chgpt + 1, n-1);
    }
    private void swap(int[] a, int u, int v){
        int t = a[u];
        a[u] = a[v];
        a[v] = t;
    }
    private void reverse(int[] a,int u, int v){
        while (u < v){
            swap(a, u, v);
            u += 1;
            v -= 1;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
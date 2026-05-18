class Solution {
    public int findDuplicate(int[] nums) {
        int[] a = nums;
        int slow = 0, fast = 0;
        do {
            slow = a[slow];
            fast = a[a[fast]];
        } while (slow != fast);

        fast = 0;
        while (slow != fast){
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
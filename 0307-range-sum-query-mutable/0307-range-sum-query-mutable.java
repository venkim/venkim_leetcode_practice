class NumArray {
    int[] nums;
    int[] bitary;
    int n;
    public NumArray(int[] nums) {
        this.nums = nums;
        this.n = nums.length;
        this.bitary = new int[1+n];
        for(int i = 0; i < n; i++){
            init(i, nums[i]);
        }
    }
    private void init(int i, int val){
        i++;    // 1base indexing
        while (i <= n){
            bitary[i] += val;
            i += lsb(i);
        }
    }
    public void update(int index, int val) {
        int diff = val - nums[index];
        nums[index] = val;
        init(index, diff);
        
    }
    
    public int sumRange(int left, int right) {
        return query(right) - query(left-1);
    }
    private int query(int u){
        int sum = 0;
        u += 1;
        while (u > 0){
            sum += bitary[u];
            u -= lsb(u);
        }
        return sum;
    }
    private int lsb(int u){
        return u & -u;
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
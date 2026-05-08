class Solution {
    private static final int REDXX = 0;
    private static final int WHITE = 1;
    private static final int BLUEX = 2;
    public void sortColors(int[] nums) {
        int n = nums.length;
        int redidx = 0;
        for(int i = 0; i < n; i += 1){
            if (nums[i] == REDXX){
                swap(nums,i, redidx);
                redidx += 1;
            }
        }

        int whtidx = redidx;
        for(int i = redidx; i < n; i++){
            if (nums[i] == WHITE){
                swap(nums, i, whtidx);
                whtidx += 1;
            }
        }
        // no need to move the blue now 
        // they would be already in place.
        
    }
    private void swap(int[] a, int u, int v){
        int t = a[u];
        a[u] = a[v];
        a[v] = t;
    }
}
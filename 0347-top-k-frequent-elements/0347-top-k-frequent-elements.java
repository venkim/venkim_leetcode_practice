class Solution {
    Map<Integer,Integer> frqmap;
    int n, k;
    public int[] topKFrequent(int[] nums, int k) {
        frqmap = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            frqmap.put(nums[i], 1 + frqmap.getOrDefault(nums[i], 0));
        }
        this.k = k;
        this.n = frqmap.size();
        int[] uniq = new int[n];
        int idx = 0;
        for(int elem: frqmap.keySet()){
            uniq[idx++] = elem;
        }
        // either sort the uniq and get uniq[n-k] or
        // use hoare;s partition method
        selectionsort(uniq, 0, n-1);
        int [] rslt = new int[k];
        for(int j = n-k; j < n; j++){
            rslt[j - (n-k)] = uniq[j];
        }
        return rslt;
    }
    private void selectionsort(int[] uniq, int lo, int hi){
        while (true){
            int pvtidx = partition(uniq, lo, hi);
            if (pvtidx == n-k){
                return;
            } else if (pvtidx < n-k){
                lo = pvtidx + 1;
            } else {
                hi = pvtidx - 1;
            }
        }
    }
    private int partition(int[] uniq, int lft, int rgt){
        int rndidx = lft + (int)( Math.random() *(rgt - lft) );
        int elem = uniq[rndidx];
        int elemfrq = frqmap.get(elem);
        swap(uniq, rndidx, rgt); // swap that element to last
        int slow = lft, fast = lft;
        while (fast < rgt){
            if (frqmap.get(uniq[fast]) < elemfrq){
                swap(uniq, slow, fast);
                slow += 1;
            }
            fast += 1;
        }
        swap(uniq, slow, rgt);
        return slow;
    }
    private void swap(int[] a, int u, int v){
        int t = a[u];
        a[u] = a[v];
        a[v] = t;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
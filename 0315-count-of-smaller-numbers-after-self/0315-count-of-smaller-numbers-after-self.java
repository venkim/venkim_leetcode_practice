class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[][] idxpos = new int[n][2];
        for(int i = 0; i < n; i++){
            idxpos[i][0] = nums[i];
            idxpos[i][1] = i;
        }
        Arrays.sort(idxpos, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                return u[0] - v[0];
            }
        });

        Integer[] rslt = new Integer[n];
        Fenwick fenins = new Fenwick(n);
        for(int i = 0; i < n; i++){
            int[] curr = idxpos[i];
            int val = curr[0];
            int idx = curr[1];

            fenins.update(idx, 1);
            rslt[idx] = fenins.query(n) - fenins.query(idx);
        }
        return Arrays.asList(rslt);
    }
    class Fenwick {
        int[] fenary;
        int n;
        public Fenwick(int sz){
            this.n = sz + 1;
            fenary = new int[1+n];
        }
        public int query(int idx){
            idx += 1;
            int sum = 0;
            while (idx > 0){
                sum += fenary[idx];
                idx -= lsb(idx);
            }
            return sum;
        }
        public void update(int idx, int val){
            idx += 1;   // 1-index
            while (idx <= n){
                fenary[idx] += val;
                idx += lsb(idx);
            }
        }
        public int lsb(int u){
            return (u & (-u));
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
class Solution {
    int n;
    public List<List<Integer>> permuteUnique(int[] a) {
        List<List<Integer>> rslt = new ArrayList<>();
        Arrays.sort(a);

        this.n = a.length; 
        boolean[] vis = new boolean[n];
        helper(a, vis, new ArrayList<>(), rslt);
        return rslt;
    }
    private void helper(int[] a, boolean[] vis, 
        List<Integer> curr, List<List<Integer>> rslt){
        if (curr.size() == this.n){
            rslt.add( new ArrayList<>(curr) );
            return;
        }
        for(int idx = 0; idx < this.n; idx += 1){
            // but for the first position, check to make
            // sure that if curr and prev are same and 
            // if previous element not visited - skip
            
            if (idx == 0 || a[idx] != a[idx-1] || vis[idx-1]){

                if (vis[idx]) continue;
                vis[idx] = true;
                curr.add(a[idx]);

                helper(a, vis, curr, rslt);

                curr.remove(curr.size() - 1);
                vis[idx] = false;
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
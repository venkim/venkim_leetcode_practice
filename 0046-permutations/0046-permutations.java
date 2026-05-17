class Solution {
    int n;
    public List<List<Integer>> permute(int[] nums) {
        int[] a = nums;
        this.n = a.length;
        List<List<Integer>> rslt = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        boolean[] vis = new boolean[n];

        helper(nums, vis, curr, rslt);
        return rslt;
    }
    private void helper(int[] a, boolean[] vis, List<Integer> curr, List<List<Integer>> rslt){
        if (curr.size() == n){
            rslt.add(new ArrayList<>(curr));
            return;
        }
        for(int i = 0; i < n; i++){
            if (!vis[i]){
                vis[i] = true;
                curr.add(a[i]);
                helper(a, vis, curr, rslt);
                curr.remove(curr.size() - 1);
                vis[i] = false;
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
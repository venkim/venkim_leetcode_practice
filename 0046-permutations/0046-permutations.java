class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> rslt = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        int n = nums.length;
        boolean[] vis = new boolean[n];
        helper(nums, vis, curr, rslt);
        return rslt;
    }
    private void helper(int[] nums, boolean[] vis, List<Integer> curr, 
            List<List<Integer>> rslt){
        int n = vis.length;
        if (curr.size() == n){
            rslt.add(new ArrayList<>(curr));
            return;
        }

        for(int i = 0; i < n; i++){
            if (!vis[i]){
                vis[i] = true;
                curr.add(nums[i]);
                helper(nums, vis, curr, rslt);
                curr.remove(curr.size() - 1);
                vis[i] = false;
            }
        }

    }
}
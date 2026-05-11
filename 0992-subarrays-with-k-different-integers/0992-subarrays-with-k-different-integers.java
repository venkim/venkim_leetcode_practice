class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return helperlessthan(nums, k) - helperlessthan(nums, k-1);
    }
    // count number of arrays that have atmost
    // tgt unique characters
    private int helperlessthan(int[] a, int tgt){
        Map<Integer,Integer> frqmap = new HashMap<>();
        int lft = 0, rgt = 0, curlen = 0, rslt = 0;
        for(rgt = 0; rgt < a.length; rgt++){
            int elem = a[rgt];
            frqmap.put(elem, 1 + frqmap.getOrDefault(elem, 0));
            while (lft <= rgt && frqmap.size() > tgt){
                int roll = a[lft++];
                frqmap.put(roll, frqmap.get(roll) - 1);
                if (frqmap.get(roll) == 0){
                    frqmap.remove(roll);
                }
            }
            // not only length - but each array satisfies the condition
            curlen = rgt - lft + 1;
            rslt += curlen;
        }
        return rslt;
    }
}
class Solution {
    public int maximumLength(int[] nums) {
        Long max = Long.MIN_VALUE;
        Map<Long,Integer> frqmap = new HashMap<>();
        for(int x: nums){
            frqmap.put(x*1L, 1 + frqmap.getOrDefault(x*1L, 0));
            max = Math.max(max, x);
        }
        int rslt = 1;
        int oneCount = frqmap.getOrDefault(1L, 0);
        if (oneCount % 2 == 1){
            rslt = Math.max(rslt, oneCount);
        } else {
            rslt = Math.max(rslt, oneCount - 1);
        }
        frqmap.remove(1L);
        for(long key: frqmap.keySet()){
            long curr = key;
            int curlen = 0;
            //System.out.println("key is " + key);
            while (frqmap.containsKey(curr) && frqmap.get(curr) > 1){
                curr = curr * curr;
                curlen += 2;
                //System.out.println("curlen inside loop is " + curlen);
            }
            //System.out.println("curlen is " + curlen);
            if (frqmap.containsKey(curr)){
                rslt = Math.max(rslt, curlen + 1);
            } else {
                rslt = Math.max(rslt, curlen - 1);
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
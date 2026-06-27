class Solution {
    public int maximumLength(int[] nums) {
        Map<Long,Integer> frqmap = new HashMap<>();
        for(int x: nums){
            frqmap.put( (long) x, 1 + frqmap.getOrDefault((long)x, 0));
        }
        // handle 1s separately   
        int oneCnt = frqmap.getOrDefault(1L, 0);
        int rslt = (oneCnt %  2 == 1)  ? oneCnt : oneCnt - 1;
        frqmap.remove(1L);

        for(long num: frqmap.keySet()){
            int curlen = 0;
            long x = num;

            while (frqmap.containsKey(x) && frqmap.get(x) > 1){
                curlen += 2;
                x *= x;
                //System.out.println("curlen is " + curlen);
            }

            rslt = Math.max(rslt, curlen + (frqmap.containsKey(x) ? 1 : -1));
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
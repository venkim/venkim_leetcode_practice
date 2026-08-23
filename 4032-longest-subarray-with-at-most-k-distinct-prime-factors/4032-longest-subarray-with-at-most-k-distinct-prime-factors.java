class Solution {
    Map<Integer,List<Integer>> factors;
    public int longestSubarray(int[] nums, int k) {
        // keep track of largest element
        int MX = nums[0];
        for(int i = 0; i < nums.length; i++){
            MX = Math.max(MX, nums[i]);
        }
        // keep a list of factors for each number
        factors = new HashMap<>();
        for(int i = 2; i <= MX; i++){
            if (!factors.containsKey(i)){
                factors.putIfAbsent(i, new ArrayList<>());
                factors.get(i).add(i);
                for(int j = 2*i; j <= MX; j += i){
                    factors.putIfAbsent(j, new ArrayList<>());
                    factors.get(j).add(i);
                }
            }
        }
        /** 
        for(Map.Entry<Integer,List<Integer>> ent: factors.entrySet()){
            System.out.println("key is " + ent.getKey());
            System.out.println("Val is " + ent.getValue());
        }
        */

        int lft = 0, maxlen = 0;
        Map<Integer,Integer> cnt = new HashMap<>();
        for(int rgt = 0; rgt < nums.length; rgt += 1){
            int num = nums[rgt];
            for(int p: factors.get(num)){
                cnt.put(p, cnt.getOrDefault(p, 0) + 1);
            }
            if (cnt.size() > k){
                for(int pfact: factors.get(nums[lft])){
                    cnt.put(pfact, cnt.get(pfact) - 1);
                    if (cnt.get(pfact) == 0){
                        cnt.remove(pfact);
                    }
                }
                lft += 1;
            }
            maxlen = Math.max(maxlen, rgt - lft + 1);
        }
        return maxlen;


    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
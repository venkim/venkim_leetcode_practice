class Solution {
    public int minimumDistance(int[] nums) {
        Map<Integer, List<Integer>> posmap;
        posmap = new HashMap<>();
        boolean tripleExists = false;
        for(int i = 0; i < nums.length; i++){
            posmap.putIfAbsent(nums[i], new ArrayList<>());
            posmap.get(nums[i]).add(i);
            if (posmap.get(nums[i]).size() == 3){
                tripleExists = true;
            }
        }
        int maxdis = Integer.MAX_VALUE, curdis = Integer.MAX_VALUE;
        for(Map.Entry<Integer,List<Integer>> ent: posmap.entrySet()){
            List<Integer> lst = ent.getValue();
            if (lst.size() < 3) continue;

            for(int i = 2; i < lst.size(); i++){
                curdis = Math.abs(lst.get(i) - lst.get(i-1) ) + 
                         Math.abs(lst.get(i-1) - lst.get(i-2) ) + 
                         Math.abs(lst.get(i) - lst.get(i-2) );
                maxdis = Math.min(maxdis, curdis);
            }
        }
        if (maxdis == Integer.MAX_VALUE) return -1;
        return maxdis;
    }
}
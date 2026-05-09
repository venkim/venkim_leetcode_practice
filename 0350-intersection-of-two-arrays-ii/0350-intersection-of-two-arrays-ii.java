class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length){
            return intersect(nums2, nums1);
        }
        Map<Integer,Integer> frqmap = new HashMap<>();
        for(int x: nums1){
            frqmap.put(x, 1 + frqmap.getOrDefault(x, 0));
        }

        Map<Integer,Integer> t = new HashMap<>();
        for(int x: nums2){
            if (frqmap.containsKey(x)){
                t.put(x, 1 + t.getOrDefault(x, 0));
                if (frqmap.get(x) == 1){
                    frqmap.remove(x);
                } else {
                    frqmap.put(x, frqmap.get(x) - 1);
                }
            }
        }

        int cnt = 0;
        for(int tx: t.values()){
            cnt += tx;
        }
        int[] rslt = new int[cnt];
        int idx = 0;
        for(Map.Entry<Integer,Integer> ent: t.entrySet()){
            int freq = ent.getValue();
            while (freq-- > 0){
                rslt[idx++] = ent.getKey();
            }
        }
        return rslt;
    }
}
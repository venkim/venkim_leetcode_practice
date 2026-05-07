class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Deque<Integer> dq = new ArrayDeque<>();
        int n = nums2.length;
        int[] rslt = new int[n];
        Arrays.fill(rslt, -1);
        for(int i = n-1; i >= 0; i--){
            while (!dq.isEmpty() && nums2[dq.peekLast()] < nums2[i]){
                dq.pollLast();
            }
            if (!dq.isEmpty()){
                rslt[i] = nums2[dq.peekLast()];
            } 
            dq.offerLast(i);
        }
        Map<Integer,Integer> posmap = new HashMap<>();
        for(int i = 0; i < n; i++){
            posmap.put(nums2[i], i);
        }

        int m = nums1.length;
        int [] res = new int[m];
        for(int i = 0; i < m; i++){
            int cand = nums1[i];
            int idx = posmap.get(cand);
            res[i] = rslt[idx];
        }
        return res;
    }
}
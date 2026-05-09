class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int[] nxtgreater = new int[n];
        Arrays.fill(nxtgreater, -1);
        Deque<Integer> dq = new ArrayDeque<>();
        for(int i = n-1; i >= 0; i--){
            while (!dq.isEmpty() && nums2[dq.peekLast()] < nums2[i]){
                // elements smaller current will not serve as 
                // greater for elements in the earlier nominal order
                dq.pollLast();
            }
            if (!dq.isEmpty()){
                nxtgreater[i] = nums2[dq.peekLast()];
            }
            dq.offerLast(i);
        }

        Map<Integer,Integer> pos2map = new HashMap<>();
        for(int i = n-1; i >= 0; i--){
            pos2map.put(nums2[i], i);
        }
        // actual elements greater than element at index needs 2b placed here
        int[] rslt = new int[m];
        for(int i = 0; i < m; i++){
            int cand = nums1[i];
            int idx2 = pos2map.get(cand);
            rslt[i] = nxtgreater[idx2];
        }
        return rslt;
    }
}
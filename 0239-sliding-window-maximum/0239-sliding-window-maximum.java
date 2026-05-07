class Solution {
    public int[] maxSlidingWindow(int[] a, int k) {
        int n = a.length;
        int[] rslt = new int[n-k+1];

        Deque<Integer> dq = new ArrayDeque<>();
        for(int i = 0; i < k; i++){
            while (!dq.isEmpty() && a[dq.peekLast()] < a[i]){
                dq.pollLast();
            }
            dq.offerLast(i);
        }

        rslt[0] = a[dq.peekFirst()];
        for(int i = k; i < n ; i++){

            // clean out elements that dont belong
            int threshold = i - k;
            while (!dq.isEmpty() && dq.peekFirst() <= threshold){
                dq.pollFirst();
            }

            while (!dq.isEmpty() && a[dq.peekLast()] < a[i]){
                dq.pollLast();
            }
            dq.offerLast(i);
            rslt[i - k + 1] = a[dq.peekFirst()];
        }
        return rslt;
    }
}
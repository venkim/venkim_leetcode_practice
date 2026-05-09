class Solution {
    public int maxEvents(int[][] events) {
        Arrays.sort(events, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                if (u[0] != v[0])
                    return u[0] - v[0];
                return u[1] - v[1];
            }
        });
        int n = events.length, idx = 0;
        int rslt = 0, maxevtday = 0;
        // we will enqueue all the end dates in here
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        while (idx < n || !pq.isEmpty()){
            if (pq.isEmpty()){
                maxevtday = events[idx][0];
            }
            while (idx < n && maxevtday == events[idx][0]){
                // enq all the end dates here for which evts starting on maxday.
                pq.offer( events[idx][1] );
                idx += 1;
            }

            if (!pq.isEmpty()){
                // attend this event
                rslt += 1;
                // mark this day as attended.
                maxevtday += 1;
                // remove that one event
                pq.poll();
            }

            // remove events that cannot be attended.
            while (!pq.isEmpty()){
                if (pq.peek() < maxevtday){
                    pq.poll();
                } else {
                    break;
                }
            }
        }
        return rslt;
    }
}
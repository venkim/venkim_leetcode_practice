class Solution {
    public int maxEvents(int[][] events) {
        int n = events.length;
        Arrays.sort(events, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                if (u[0] != v[0])
                    return u[0] - v[0];
                return u[1] - v[1];
            }
        });

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int maxevtday = 0, idx = 0, rslt = 0;
        while (idx < n || !pq.isEmpty()){
            if (pq.isEmpty()){
                maxevtday = events[idx][0];
            }
            while (idx < n && maxevtday == events[idx][0]){
                // enqueue all those events that can be attended
                pq.offer( events[idx][1] );
                idx += 1;
            }

            if (!pq.isEmpty()){
                // incr result
                rslt += 1;
                // incr the event day - that is already attended
                maxevtday += 1;
                // remove that early event
                pq.poll();
            }

            // now clear out all events that are older than maxevtday
            while (!pq.isEmpty() && pq.peek() < maxevtday){
                pq.poll();
            }
        }
        return rslt;
        
    }
}
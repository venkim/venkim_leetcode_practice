class Solution {
    public int minMeetingRooms(int[][] intervals) {
        Arrays.sort(intervals, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                return u[0] - v[0];
            }
        });
        int n = intervals.length;
        int minrooms = 1;
        // take the smallest one one - used for inserting the end points
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(intervals[0][1]);
        for(int i = 1; i < n; i++){
            int cursta = intervals[i][0];
            int curend = intervals[i][1];
            while (!pq.isEmpty() && pq.peek() <= cursta){
                pq.poll();
            }
            pq.offer( curend );
            minrooms = Math.max(minrooms, pq.size());
        }
        return minrooms;
    }
}
class EventManager {
    PriorityQueue<int[]> eventpq;
    Map<Integer,Integer> evtmap;
    public EventManager(int[][] events) {
        eventpq = new PriorityQueue<int[]>(
            new Comparator<int[]>(){
                public int compare(int[] u, int[] v){
                    if (u[1] != v[1])
                        return v[1] - u[1];
                    return u[0] - v[0];
                }
            }
        );
        evtmap = new HashMap<>();
        for(int[] event: events){
            int evtid = event[0];
            int priox = event[1];
            evtmap.put(evtid, priox);
            eventpq.offer(new int[]{evtid, priox});
        }
    }
    
    public void updatePriority(int eventId, int newPriority) {
        evtmap.put(eventId, newPriority);
        eventpq.offer(
            new int[]{eventId, newPriority}
        );
    }
    
    public int pollHighest() {
        while (!eventpq.isEmpty()){
            int[] evt = eventpq.peek();
            if (!evtmap.containsKey(evt[0])){
                eventpq.poll();
            } else if (evtmap.get(evt[0]) != evt[1]){
                eventpq.poll();
            } else {
                break;
            }
        }
        if (!eventpq.isEmpty()){
            int[] res = eventpq.poll();
            evtmap.remove(res[0]);
            return res[0];
        }
        return -1;
    }
}

/**
 * Your EventManager object will be instantiated and called as such:
 * EventManager obj = new EventManager(events);
 * obj.updatePriority(eventId,newPriority);
 * int param_2 = obj.pollHighest();
 */
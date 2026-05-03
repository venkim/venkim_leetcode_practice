class LFUCache {
    int capacity, mincount;
    Map<Integer,Integer> key2Val;
    Map<Integer,Integer> key2Count;
    Map<Integer, LinkedHashSet<Integer>> count2Keys;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.mincount = 0;
        this.key2Val = new HashMap<>();
        this.key2Count = new HashMap<>();
        this.count2Keys = new HashMap<>();
    }
    
    public int get(int key) {
        if (!key2Val.containsKey(key)){
            return -1;
        }
        int curcount = key2Count.get(key);
        count2Keys.get(curcount).remove(key);
        if (count2Keys.get(curcount).size() == 0 && mincount == curcount){
            mincount += 1;
        }
        updateCount(key, curcount + 1);
        return key2Val.get(key);
    }

    
    public void put(int key, int value) {
        if (key2Val.containsKey(key)){
            key2Val.put(key, value);
            // no change to capacity
            int curcount = key2Count.get(key);
            count2Keys.get(curcount).remove(key);
            if (count2Keys.get(curcount).size() == 0 && mincount == curcount){
                mincount += 1;
            }
            updateCount(key, 1 + curcount);
            return;
        }
        if (key2Val.size() >= capacity)
            removeMinKey();
        
        mincount = 1;
        key2Val.put(key, value);
        updateCount(key, mincount);
    }
    private void updateCount(int key, int cnt){
        key2Count.put(key, cnt);
        count2Keys.putIfAbsent(cnt, new LinkedHashSet<>());
        count2Keys.get(cnt).add(key);
    }
    private void removeMinKey(){
        int minKey = count2Keys.get(mincount).getFirst();
        // remove from keyval
        key2Val.remove(minKey);
        key2Count.remove(minKey);
        count2Keys.get(mincount).remove(minKey);
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
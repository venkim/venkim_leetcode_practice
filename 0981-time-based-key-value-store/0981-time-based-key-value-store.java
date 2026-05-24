class TimeMap {
    Map<String,TreeMap<Integer,String>> kvtmap;
    public TimeMap() {
        kvtmap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        kvtmap.putIfAbsent(key, new TreeMap<>());
        kvtmap.get(key).put(timestamp, value);
    }
    
    public String get(String key, int timestamp) {
        if (!kvtmap.containsKey(key))
            return "";
        TreeMap<Integer,String> tmap = kvtmap.get(key);
        Integer flrkey = tmap.floorKey(timestamp);
        if (flrkey == null){
            return "";
        }
        return tmap.get(flrkey);
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna
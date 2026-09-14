class LRUCache {
    static class Node {
        int key;
        int value;
        Node(int k, int v){
            this.key = k;
            this.value = v;
        }
        Node prev, next;
    }
    int capacity;
    Map<Integer, Node> nodeMap;
    Node head, tail;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);
        this.head.next = tail;
        this.tail.prev = head;
        this.nodeMap = new HashMap<>();
    }
    public int get(int key) {
        if (!nodeMap.containsKey(key))
            return -1;
        Node curr = nodeMap.get(key);

        remove(curr);
        add2Head(curr);
        return curr.value;
    }
    private void remove(Node curr){
        curr.prev.next = curr.next;
        curr.next.prev = curr.prev;
        nodeMap.remove(curr.key);
    }
    private void add2Head(Node curr){
        Node saveFirst = head.next;

        head.next = curr;
        curr.next = saveFirst;

        saveFirst.prev = curr;
        curr.prev = head;
        nodeMap.put(curr.key, curr);
    }
    public void put(int key, int value) {
        if (nodeMap.containsKey(key)){
            // already there - no issues with capacity
            Node curr = nodeMap.get(key);

            remove(curr);
            curr.value = value;
            add2Head(curr);
            return;
        }
        // first time adding this key and value
        Node curr = new Node(key,value);
        add2Head(curr);
        nodeMap.put(key, curr);

        if (nodeMap.size() > capacity){
            removeTailNode();
        }
    }
    private void removeTailNode(){
        Node toRem = tail.prev;
        remove(toRem);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
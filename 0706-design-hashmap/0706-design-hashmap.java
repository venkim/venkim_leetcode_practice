class MyHashMap {
    static class Node {
        int key;
        int value;
        Node next;
        Node prev;
        public Node(int k, int v){
            this.key = k;
            this.value = v;
            this.next = null;
            this.prev = null;
        }
    }
    Node[] bkarray;
    int KEYSPACE = 1024;
    public MyHashMap() {
        bkarray = new Node[KEYSPACE];
    }
    private int getHashCode(int key){
        return Integer.hashCode(key) % KEYSPACE;
    }
    
    public void put(int key, int value) {
        int hashkey = getHashCode(key);
        if (bkarray[hashkey] == null){
            bkarray[hashkey] = new Node(-1, -1);
        }
        Node curr = bkarray[hashkey];
        Node prev = null;   
        while (curr != null){
            if (curr.key == key){
                curr.value = value;
                return;
            }
            prev = curr;
            curr = curr.next;
        }
        prev.next = new Node(key, value);     
    }
    // given a key get the value
    public int get(int key) {
        int hashkey = getHashCode(key);
        if (bkarray[hashkey] == null){
            return -1;
        }
        Node curr = bkarray[hashkey];
        while (curr != null){
            if (curr.key == key){
                return curr.value;
            }
            curr = curr.next;
        }
        // we searched the list and did not find
        return -1;

    }
    
    public void remove(int key) {
        int hashkey = getHashCode(key);
        if (bkarray[hashkey] == null){
            return;
        }
        Node curr = bkarray[hashkey];
        Node prev = null;
        while (curr != null){
            if (curr.key == key){
                prev.next = curr.next;
                return;
            }
            prev = curr;
            curr = curr.next;
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */
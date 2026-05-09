class MyCircularQueue {
    int[] arr;
    int head, tail, k, sz;
    public MyCircularQueue(int k) {
        this.arr = new int[k];
        this.head = 0;
        this.tail = 0;
        this.sz = 0;
        this.k = k;
    }
    
    public boolean enQueue(int value) {
        if (isFull()) return false;
        arr[tail] = value;
        tail = (tail + 1) % k;
        sz += 1;
        return true;
    }
    
    public boolean deQueue() {
        if (isEmpty()) return false;
        int rtnval = arr[head];
        head = (head + 1) % k;
        sz -= 1;
        return true;
    }
    
    public int Front() {
        if (isEmpty()) return -1;
        return arr[head];
    }
    
    public int Rear() {
        if (isEmpty()) return -1;
        int lastidx = (tail - 1 + k) % k;
        return arr[lastidx];
    }
    
    public boolean isEmpty() {
        return (sz == 0);
    }
    
    public boolean isFull() {
        return (sz == k);
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */
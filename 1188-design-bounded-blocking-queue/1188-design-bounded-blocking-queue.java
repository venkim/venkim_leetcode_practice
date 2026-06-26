class BoundedBlockingQueue {
    private final Lock lock;
    private final Condition notFull, notEmpty;
    int[] bqary;
    int sz = 0;
    int capacity = 0, head = 0, tail = 0;

    public BoundedBlockingQueue(int capacity) {
        this.lock = new ReentrantLock();
        this.capacity = capacity;
        this.bqary = new int[capacity];
        this.notEmpty = lock.newCondition();
        this.notFull = lock.newCondition();
        this.head = this.tail = 0;
    }
    
    public void enqueue(int element) throws InterruptedException {
        lock.lock();
        try {
            while (sz == capacity){
                notFull.await();
            }
            bqary[tail] = element;
            tail = (tail + 1) % capacity;
            this.sz += 1;
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
    }
    
    public int dequeue() throws InterruptedException {
        lock.lock();
        try {
            while (sz == 0){
                notEmpty.await();
            }
            int rtn = bqary[head];
            head = (head +1) % capacity;
            sz -= 1;
            notFull.signal();
            return rtn;

        } finally {
            lock.unlock();
        }
    }
    
    public int size() {
        lock.lock();
        try {
            return this.sz;
        } finally{
            lock.unlock();
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
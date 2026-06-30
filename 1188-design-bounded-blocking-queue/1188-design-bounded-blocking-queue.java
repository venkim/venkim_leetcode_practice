class BoundedBlockingQueue {
    int capacity;
    private ReentrantLock relock;
    private Condition NOT_FULL;
    private Condition NOT_EMPTY;
    Queue<Integer> q;

    public BoundedBlockingQueue(int capacity) {
        this.capacity = capacity;
        relock = new ReentrantLock();
        NOT_FULL = relock.newCondition();
        NOT_EMPTY = relock.newCondition();
        q = new LinkedList<>();
    }
    
    public void enqueue(int element) throws InterruptedException {
        relock.lock();
        try {
            while (q.size() == capacity){
                NOT_FULL.await();
            }
            q.offer(element);
            NOT_EMPTY.signal();
        } finally {
            relock.unlock();
        }
    }
    
    public int dequeue() throws InterruptedException {
        relock.lock();
        try {
            while (q.size() == 0){
                NOT_EMPTY.await();
            }
            int rtn = q.poll();
            NOT_FULL.signal();
            return rtn;
        } finally {
            relock.unlock();
        }
        
    }
    
    public int size() {
        relock.lock();
        try  {
            return q.size();
        } finally {
            relock.unlock();
        }

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna